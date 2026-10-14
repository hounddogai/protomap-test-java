package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationMappingStore store = ValidationMappingStores.newMemoryValidationMappingStore();
        ValidationMapping item = ValidationMappings.newValidationMapping("code-160", "label-343");
        store.save(item);
        ValidationMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
