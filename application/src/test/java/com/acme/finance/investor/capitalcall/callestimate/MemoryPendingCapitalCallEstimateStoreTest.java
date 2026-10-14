package com.acme.finance.investor.capitalcall.callestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingCapitalCallEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingCapitalCallEstimateStore store = PendingCapitalCallEstimateStores.newMemoryPendingCapitalCallEstimateStore();
        PendingCapitalCallEstimate item = PendingCapitalCallEstimates.newPendingCapitalCallEstimate("code-38", "title-169");
        store.save(item);
        PendingCapitalCallEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
