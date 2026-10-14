package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalCapitalCallEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalCapitalCallEstimateStore store = RegionalCapitalCallEstimateStores.newMemoryRegionalCapitalCallEstimateStore();
        RegionalCapitalCallEstimate item = RegionalCapitalCallEstimates.newRegionalCapitalCallEstimate("code-357", "title-758");
        store.save(item);
        RegionalCapitalCallEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
