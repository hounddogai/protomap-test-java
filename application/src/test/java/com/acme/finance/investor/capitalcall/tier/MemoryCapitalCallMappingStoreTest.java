package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCapitalCallMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        CapitalCallMappingStore store = CapitalCallMappingStores.newMemoryCapitalCallMappingStore();
        CapitalCallMapping item = CapitalCallMappings.newCapitalCallMapping("code-87", "title-449");
        store.save(item);
        CapitalCallMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
