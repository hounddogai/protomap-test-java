package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitThresholdStore store = SpendLimitThresholdStores.newMemorySpendLimitThresholdStore();
        SpendLimitThreshold item = SpendLimitThresholds.newSpendLimitThreshold("code-643", "label-467");
        store.save(item);
        SpendLimitThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
