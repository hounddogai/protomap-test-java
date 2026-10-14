package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalCapitalCallMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalCapitalCallMappingStore store = GlobalCapitalCallMappingStores.newMemoryGlobalCapitalCallMappingStore();
        GlobalCapitalCallMapping item = GlobalCapitalCallMappings.newGlobalCapitalCallMapping("code-723", "title-897");
        store.save(item);
        GlobalCapitalCallMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
