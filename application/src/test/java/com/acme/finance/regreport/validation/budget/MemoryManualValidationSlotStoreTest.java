package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualValidationSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualValidationSlotStore store = ManualValidationSlotStores.newMemoryManualValidationSlotStore();
        ManualValidationSlot item = ManualValidationSlots.newManualValidationSlot("code-441", "title-872");
        store.save(item);
        ManualValidationSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
