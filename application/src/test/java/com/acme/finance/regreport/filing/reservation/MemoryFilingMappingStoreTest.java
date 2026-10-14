package com.acme.finance.regreport.filing.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingMappingStore store = FilingMappingStores.newMemoryFilingMappingStore();
        FilingMapping item = FilingMappings.newFilingMapping("code-946", "label-409");
        store.save(item);
        FilingMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
