package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultTaxReturnRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultTaxReturnRequestStore store = DefaultTaxReturnRequestStores.newMemoryDefaultTaxReturnRequestStore();
        DefaultTaxReturnRequest item = DefaultTaxReturnRequests.newDefaultTaxReturnRequest("code-203", "label-984");
        store.save(item);
        DefaultTaxReturnRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
