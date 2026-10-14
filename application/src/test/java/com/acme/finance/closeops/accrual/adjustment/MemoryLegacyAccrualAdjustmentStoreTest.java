package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyAccrualAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyAccrualAdjustmentStore store = LegacyAccrualAdjustmentStores.newMemoryLegacyAccrualAdjustmentStore();
        LegacyAccrualAdjustment item = LegacyAccrualAdjustments.newLegacyAccrualAdjustment("code-879", "title-157");
        store.save(item);
        LegacyAccrualAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
