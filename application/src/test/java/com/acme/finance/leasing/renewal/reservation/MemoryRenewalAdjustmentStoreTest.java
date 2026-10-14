package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalAdjustmentStore store = RenewalAdjustmentStores.newMemoryRenewalAdjustmentStore();
        RenewalAdjustment item = RenewalAdjustments.newRenewalAdjustment("code-138", "title-299");
        store.save(item);
        RenewalAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
