package com.acme.finance.cashmgmt.sweep.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySweepBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        SweepBudgetStore store = SweepBudgetStores.newMemorySweepBudgetStore();
        SweepBudget item = SweepBudgets.newSweepBudget("code-140", "name-269");
        store.save(item);
        SweepBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
