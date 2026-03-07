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
    
    @Test
    void testAddContact() {

        Contact contact = new Contact(
                "Aman",
                "Verma",
                "XYZ Street",
                "Bhopal",
                "MP",
                "462001",
                "8888888888",
                "aman@gmail.com"
        );

        addressBookService.addContact(contact);

        assertEquals(1, addressBookService.getContacts().size());
        assertEquals("Aman", addressBookService.getContacts().get(0).getFirstName());
    }
    
}