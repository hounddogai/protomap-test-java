package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitScoreStore store = SpendLimitScoreStores.newMemorySpendLimitScoreStore();
        SpendLimitScore item = SpendLimitScores.newSpendLimitScore("code-114", "name-557");
        store.save(item);
        SpendLimitScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
