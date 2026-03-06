package com.addressbookapp.service;

import com.addressbookapp.model.Contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AddressBookServiceTest {

    private AddressBookService addressBookService;

    @BeforeEach
    void setUp() {
        addressBookService = new AddressBookService();
    }

    @Test
    void testCreateContact() {

        Contact contact = new Contact(
                "Rudra",
                "Raj",
                "ABC Street",
                "Indore",
                "MP",
                "452001",
                "9999999999",
                "rudra@gmail.com");

        assertEquals("Rudra", contact.getFirstName());
        assertEquals("Indore", contact.getCity());
        assertEquals("MP", contact.getState());
    }
    
}