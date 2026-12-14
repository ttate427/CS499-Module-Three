
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContactServiceTest {

    private ContactService service;
    private Contact contact1;
    private Contact contact2;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        contact1 = new Contact("001", "John", "Doe", "1234567890", "123 Main St");
        contact2 = new Contact("002", "Jane", "Smith", "0987654321", "456 Elm St");
    }

    // Test adding a contact
    @Test
    void testAddContact() {
        service.addContact(contact1);
        assertEquals(contact1, service.getContact("001"));
    }

    // Test adding a contact with duplicate ID
    @Test
    void testAddDuplicateContact() {
        service.addContact(contact1);
        Contact duplicate = new Contact("001", "Mike", "Brown", "1112223333", "789 Oak St");
        assertThrows(IllegalArgumentException.class, () -> service.addContact(duplicate));
    }

    // Test deleting a contact
    @Test
    void testDeleteContact() {
        service.addContact(contact1);
        service.deleteContact("001");
        assertNull(service.getContact("001"));
    }

    // Test deleting a contact that doesn't exist
    @Test
    void testDeleteNonExistentContact() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("999"));
    }

    // Test updating first name
    @Test
    void testUpdateFirstName() {
        service.addContact(contact1);
        service.updateContact("001", "firstName", "Mike");
        assertEquals("Mike", service.getContact("001").getFirstName());
    }

    // Test updating last name
    @Test
    void testUpdateLastName() {
        service.addContact(contact1);
        service.updateContact("001", "lastName", "Brown");
        assertEquals("Brown", service.getContact("001").getLastName());
    }

    // Test updating phone
    @Test
    void testUpdatePhone() {
        service.addContact(contact1);
        service.updateContact("001", "phone", "1112223333");
        assertEquals("1112223333", service.getContact("001").getPhone());
    }

    // Test updating address
    @Test
    void testUpdateAddress() {
        service.addContact(contact1);
        service.updateContact("001", "address", "789 Oak St");
        assertEquals("789 Oak St", service.getContact("001").getAddress());
    }

    // Test updating a non-existent contact
    @Test
    void testUpdateNonExistentContact() {
        assertThrows(IllegalArgumentException.class,
                () -> service.updateContact("999", "firstName", "Mike"));
    }

    // Test updating an invalid field
    @Test
    void testUpdateInvalidField() {
        service.addContact(contact1);
        assertThrows(IllegalArgumentException.class,
                () -> service.updateContact("001", "email", "john@example.com"));
    }

    // Test updating with a null field
    @Test
    void testUpdateNullField() {
        service.addContact(contact1);
        assertThrows(IllegalArgumentException.class,
                () -> service.updateContact("001", null, "Mike"));
    }

    // Test updating with an invalid value
    @Test
    void testUpdateInvalidValue() {
        service.addContact(contact1);
        assertThrows(IllegalArgumentException.class,
                () -> service.updateContact("001", "phone", "123"));
        assertEquals("1234567890", service.getContact("001").getPhone());
    }
}
