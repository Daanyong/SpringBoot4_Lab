package com.inspirecamp7.myspringboot4lab;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import com.inspirecamp7.myspringboot4lab.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    private Book createSampleBook1() {
        return Book.builder()
                .title("스프링 부트 입문")
                .author("홍길동")
                .isbn("9788956746425")
                .price(30000)
                .publishDate(LocalDate.of(2025, 5, 7))
                .build();
    }

    private Book createSampleBook2() {
        return Book.builder()
                .title("JPA 프로그래밍")
                .author("박둘리")
                .isbn("9788956746432")
                .price(35000)
                .publishDate(LocalDate.of(2025, 4, 30))
                .build();
    }

    @Test
    void testCreateBook() {
        Book saved = bookRepository.save(createSampleBook1());

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getTitle()).isEqualTo("스프링 부트 입문");
        assertThat(saved.getIsbn()).isEqualTo("9788956746425");
    }

    @Test
    void testFindByIsbn() {
        bookRepository.save(createSampleBook1());

        Book found = bookRepository.findByIsbn("9788956746425")
                .orElseThrow(() -> new AssertionError("ISBN으로 도서를 찾을 수 없습니다."));

        assertThat(found.getTitle()).isEqualTo("스프링 부트 입문");
        assertThat(found.getAuthor()).isEqualTo("홍길동");
    }

    @Test
    void testFindByAuthor() {
        bookRepository.save(createSampleBook1());
        bookRepository.save(createSampleBook2());

        List<Book> booksByAuthor = bookRepository.findByAuthor("홍길동");

        assertThat(booksByAuthor).hasSize(1);
        assertThat(booksByAuthor.get(0).getIsbn()).isEqualTo("9788956746425");
    }

    @Test
    void testUpdateBook() {
        Book saved = bookRepository.save(createSampleBook1());
        saved.setTitle("스프링 부트 입문 (개정판)");
        saved.setPrice(32000);

        Book updated = bookRepository.saveAndFlush(saved);

        assertThat(updated.getTitle()).isEqualTo("스프링 부트 입문 (개정판)");
        assertThat(updated.getPrice()).isEqualTo(32000);
    }

    @Test
    void testDeleteBook() {
        Book saved = bookRepository.save(createSampleBook1());
        Long id = saved.getId();

        bookRepository.deleteById(id);
        bookRepository.flush();

        assertThat(bookRepository.findById(id)).isEmpty();
    }
}