package com.acme.finance.investor.capitalcall.primarycallestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingCapitalCallEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingCapitalCallEstimateStore store = RollingCapitalCallEstimateStores.newMemoryRollingCapitalCallEstimateStore();
        RollingCapitalCallEstimate item = RollingCapitalCallEstimates.newRollingCapitalCallEstimate("code-72", "label-624");
        store.save(item);
        RollingCapitalCallEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
