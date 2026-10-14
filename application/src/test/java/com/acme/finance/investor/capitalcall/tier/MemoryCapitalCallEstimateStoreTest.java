package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCapitalCallEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        CapitalCallEstimateStore store = CapitalCallEstimateStores.newMemoryCapitalCallEstimateStore();
        CapitalCallEstimate item = CapitalCallEstimates.newCapitalCallEstimate("code-801", "label-591");
        store.save(item);
        CapitalCallEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
