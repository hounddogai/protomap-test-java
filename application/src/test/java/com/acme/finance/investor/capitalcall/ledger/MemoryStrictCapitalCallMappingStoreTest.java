package com.acme.finance.investor.capitalcall.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictCapitalCallMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictCapitalCallMappingStore store = StrictCapitalCallMappingStores.newMemoryStrictCapitalCallMappingStore();
        StrictCapitalCallMapping item = StrictCapitalCallMappings.newStrictCapitalCallMapping("code-567", "label-173");
        store.save(item);
        StrictCapitalCallMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
