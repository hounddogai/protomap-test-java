package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingEstimateStore store = WithholdingEstimateStores.newMemoryWithholdingEstimateStore();
        WithholdingEstimate item = WithholdingEstimates.newWithholdingEstimate("code-824", "name-223");
        store.save(item);
        WithholdingEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
