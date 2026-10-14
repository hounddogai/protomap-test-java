package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantSummaryStore store = CovenantSummaryStores.newMemoryCovenantSummaryStore();
        CovenantSummary item = CovenantSummaries.newCovenantSummary("code-988", "title-251");
        store.save(item);
        CovenantSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
