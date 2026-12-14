import java.util.HashMap;

public class ContactService {
    // Store contacts using contactId as the key
    private HashMap<String, Contact> contacts = new HashMap<>();

    // Add a contact (must have unique contactId)
    public void addContact(Contact contact) {
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists");
        }
        contacts.put(contact.getContactId(), contact);
    }

    // Delete a contact by ID
    public void deleteContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID does not exist");
        }
        contacts.remove(contactId);
    }

    // Update a contact field using one reusable method
    public void updateContact(String contactId, String field, String newValue) {
        Contact contact = contacts.get(contactId);

        if (contact == null) {
            throw new IllegalArgumentException("Contact ID does not exist");
        }

        if (field == null) {
            throw new IllegalArgumentException("Field cannot be null");
        }

        switch (field) {
            case "firstName":
                contact.setFirstName(newValue);
                break;

            case "lastName":
                contact.setLastName(newValue);
                break;

            case "phone":
                contact.setPhone(newValue);
                break;

            case "address":
                contact.setAddress(newValue);
                break;

            default:
                throw new IllegalArgumentException("Invalid contact field");
        }
    }

    // Get contact by ID (useful for testing)
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }
}
