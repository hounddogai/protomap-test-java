package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedSpendLimitTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedSpendLimitTargetStore store = BatchedSpendLimitTargetStores.newMemoryBatchedSpendLimitTargetStore();
        BatchedSpendLimitTarget item = BatchedSpendLimitTargets.newBatchedSpendLimitTarget("code-389", "title-573");
        store.save(item);
        BatchedSpendLimitTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
