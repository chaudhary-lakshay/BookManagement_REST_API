package in.lakshay.rest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.net.URI;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import in.lakshay.entity.Book;
import in.lakshay.service.IBookService;

@ExtendWith(MockitoExtension.class)
class BookRestControllerTest {
    @Mock IBookService service;
    @InjectMocks BookRestController controller;

    @Test
    void creationPointsToSavedBook() {
        Book book = new Book();
        when(service.createBook(book)).thenReturn(42L);

        var response = controller.createBook(book);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(URI.create("/api/book/find/42"), response.getHeaders().getLocation());
        assertEquals("Book '42' created!", response.getBody());
    }
}
