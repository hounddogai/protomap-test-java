package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralThresholdStore store = DeferralThresholdStores.newMemoryDeferralThresholdStore();
        DeferralThreshold item = DeferralThresholds.newDeferralThreshold("code-488", "title-430");
        store.save(item);
        DeferralThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
