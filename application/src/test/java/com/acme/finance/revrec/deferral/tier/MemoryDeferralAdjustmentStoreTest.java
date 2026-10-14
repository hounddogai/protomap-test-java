package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralAdjustmentStore store = DeferralAdjustmentStores.newMemoryDeferralAdjustmentStore();
        DeferralAdjustment item = DeferralAdjustments.newDeferralAdjustment("code-104", "title-505");
        store.save(item);
        DeferralAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
