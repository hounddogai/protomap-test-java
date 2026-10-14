package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseVarianceStore store = PeriodCloseVarianceStores.newMemoryPeriodCloseVarianceStore();
        PeriodCloseVariance item = PeriodCloseVariances.newPeriodCloseVariance("code-397", "title-756");
        store.save(item);
        PeriodCloseVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
