package com.acme.finance.revrec.deferral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralEstimateStore store = DeferralEstimateStores.newMemoryDeferralEstimateStore();
        DeferralEstimate item = DeferralEstimates.newDeferralEstimate("code-542", "title-134");
        store.save(item);
        DeferralEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
