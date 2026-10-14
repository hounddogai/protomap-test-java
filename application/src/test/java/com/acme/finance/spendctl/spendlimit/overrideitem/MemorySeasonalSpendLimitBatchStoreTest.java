package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalSpendLimitBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalSpendLimitBatchStore store = SeasonalSpendLimitBatchStores.newMemorySeasonalSpendLimitBatchStore();
        SeasonalSpendLimitBatch item = SeasonalSpendLimitBatches.newSeasonalSpendLimitBatch("code-134", "label-521");
        store.save(item);
        SeasonalSpendLimitBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
