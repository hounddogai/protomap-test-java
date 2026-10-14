package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationSlotStore store = ValidationSlotStores.newMemoryValidationSlotStore();
        ValidationSlot item = ValidationSlots.newValidationSlot("code-872", "name-246");
        store.save(item);
        ValidationSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
