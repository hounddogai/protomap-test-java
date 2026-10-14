package com.acme.finance.regreport.validation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationExceptionStore store = ValidationExceptionStores.newMemoryValidationExceptionStore();
        ValidationException item = ValidationExceptions.newValidationException("code-809", "label-603");
        store.save(item);
        ValidationException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
