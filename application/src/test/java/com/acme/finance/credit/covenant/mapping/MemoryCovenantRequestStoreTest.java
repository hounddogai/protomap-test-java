package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantRequestStore store = CovenantRequestStores.newMemoryCovenantRequestStore();
        CovenantRequest item = CovenantRequests.newCovenantRequest("code-227", "label-198");
        store.save(item);
        CovenantRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
