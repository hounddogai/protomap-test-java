package com.acme.finance.regreport.validation.validationmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledValidationMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledValidationMappingStore store = ScheduledValidationMappingStores.newMemoryScheduledValidationMappingStore();
        ScheduledValidationMapping item = ScheduledValidationMappings.newScheduledValidationMapping("code-259", "label-468");
        store.save(item);
        ScheduledValidationMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
