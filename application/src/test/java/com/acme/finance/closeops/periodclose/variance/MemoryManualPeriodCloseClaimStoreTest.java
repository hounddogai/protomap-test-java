package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualPeriodCloseClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualPeriodCloseClaimStore store = ManualPeriodCloseClaimStores.newMemoryManualPeriodCloseClaimStore();
        ManualPeriodCloseClaim item = ManualPeriodCloseClaims.newManualPeriodCloseClaim("code-180", "label-524");
        store.save(item);
        ManualPeriodCloseClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
