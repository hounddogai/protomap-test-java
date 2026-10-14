package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingAmortizationAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingAmortizationAdjustmentStore store = PendingAmortizationAdjustmentStores.newMemoryPendingAmortizationAdjustmentStore();
        PendingAmortizationAdjustment item = PendingAmortizationAdjustments.newPendingAmortizationAdjustment("code-891", "title-783");
        store.save(item);
        PendingAmortizationAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
