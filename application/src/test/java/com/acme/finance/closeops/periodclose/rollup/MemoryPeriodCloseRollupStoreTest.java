package com.acme.finance.closeops.periodclose.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseRollupStore store = PeriodCloseRollupStores.newMemoryPeriodCloseRollupStore();
        PeriodCloseRollup item = PeriodCloseRollups.newPeriodCloseRollup("code-939", "name-8");
        store.save(item);
        PeriodCloseRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
