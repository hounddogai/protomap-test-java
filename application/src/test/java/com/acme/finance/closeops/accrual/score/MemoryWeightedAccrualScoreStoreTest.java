package com.acme.finance.closeops.accrual.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedAccrualScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedAccrualScoreStore store = WeightedAccrualScoreStores.newMemoryWeightedAccrualScoreStore();
        WeightedAccrualScore item = WeightedAccrualScores.newWeightedAccrualScore("code-659", "title-957");
        store.save(item);
        WeightedAccrualScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
