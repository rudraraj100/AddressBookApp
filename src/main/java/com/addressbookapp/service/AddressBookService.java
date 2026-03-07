package com.addressbookapp.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.addressbookapp.model.Contact;
import org.springframework.stereotype.Service;

@Service
public class AddressBookService {

    private final List<Contact> contacts = new ArrayList<>();
    
    
    public List<Contact> getContactList() {
        return Collections.unmodifiableList(contacts);
    }
    
    
    
    public Contact addContact(Contact contact) {
        contacts.add(contact);
        return contact;
    }
    
    public boolean editContacts(String firstName, Contact updatedContact) {

        for (Contact contact : contacts) {

            if (contact.getFirstName().equalsIgnoreCase(firstName)) {
                contact.setAddress(updatedContact.getAddress());
                contact.setCity(updatedContact.getCity());
                contact.setState(updatedContact.getState());
                contact.setZip(updatedContact.getZip());
                contact.setPhoneNumber(updatedContact.getPhoneNumber());
                contact.setEmail(updatedContact.getEmail());
                return true;
            }
        }
        return false;
    }
}