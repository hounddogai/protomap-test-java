package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedSpendLimitWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedSpendLimitWindowStore store = WeightedSpendLimitWindowStores.newMemoryWeightedSpendLimitWindowStore();
        WeightedSpendLimitWindow item = WeightedSpendLimitWindows.newWeightedSpendLimitWindow("code-535", "label-700");
        store.save(item);
        WeightedSpendLimitWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
