package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalValidationRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalValidationRequestStore store = GlobalValidationRequestStores.newMemoryGlobalValidationRequestStore();
        GlobalValidationRequest item = GlobalValidationRequests.newGlobalValidationRequest("code-565", "title-336");
        store.save(item);
        GlobalValidationRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
