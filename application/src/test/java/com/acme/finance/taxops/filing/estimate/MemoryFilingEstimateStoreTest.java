package com.acme.finance.taxops.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingEstimateStore store = FilingEstimateStores.newMemoryFilingEstimateStore();
        FilingEstimate item = FilingEstimates.newFilingEstimate("code-622", "name-699");
        store.save(item);
        FilingEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
