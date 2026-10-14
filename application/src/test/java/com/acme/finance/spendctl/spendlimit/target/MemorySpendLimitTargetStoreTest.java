package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitTargetStore store = SpendLimitTargetStores.newMemorySpendLimitTargetStore();
        SpendLimitTarget item = SpendLimitTargets.newSpendLimitTarget("code-704", "label-151");
        store.save(item);
        SpendLimitTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
