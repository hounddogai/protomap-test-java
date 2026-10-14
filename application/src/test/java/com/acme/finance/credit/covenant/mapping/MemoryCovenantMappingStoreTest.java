package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantMappingStore store = CovenantMappingStores.newMemoryCovenantMappingStore();
        CovenantMapping item = CovenantMappings.newCovenantMapping("code-402", "title-633");
        store.save(item);
        CovenantMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
