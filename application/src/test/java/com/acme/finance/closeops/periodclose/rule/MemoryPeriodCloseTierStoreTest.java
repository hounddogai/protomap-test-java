package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseTierStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseTierStore store = PeriodCloseTierStores.newMemoryPeriodCloseTierStore();
        PeriodCloseTier item = PeriodCloseTiers.newPeriodCloseTier("code-416", "title-650");
        store.save(item);
        PeriodCloseTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
