package com.acme.finance.regreport.validation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationRequestStore store = ValidationRequestStores.newMemoryValidationRequestStore();
        ValidationRequest item = ValidationRequests.newValidationRequest("code-566", "title-811");
        store.save(item);
        ValidationRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
