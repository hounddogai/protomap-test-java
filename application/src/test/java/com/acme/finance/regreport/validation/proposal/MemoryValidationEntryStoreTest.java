package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationEntryStore store = ValidationEntryStores.newMemoryValidationEntryStore();
        ValidationEntry item = ValidationEntries.newValidationEntry("code-398", "label-224");
        store.save(item);
        ValidationEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
