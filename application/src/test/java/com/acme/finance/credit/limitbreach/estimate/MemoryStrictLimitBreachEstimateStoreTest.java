package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictLimitBreachEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictLimitBreachEstimateStore store = StrictLimitBreachEstimateStores.newMemoryStrictLimitBreachEstimateStore();
        StrictLimitBreachEstimate item = StrictLimitBreachEstimates.newStrictLimitBreachEstimate("code-196", "title-46");
        store.save(item);
        StrictLimitBreachEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
