package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationRequestStore store = ConsolidationRequestStores.newMemoryConsolidationRequestStore();
        ConsolidationRequest item = ConsolidationRequests.newConsolidationRequest("code-567", "label-278");
        store.save(item);
        ConsolidationRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
