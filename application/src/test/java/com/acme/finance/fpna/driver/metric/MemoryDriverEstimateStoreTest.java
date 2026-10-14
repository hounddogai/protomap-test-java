package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverEstimateStore store = DriverEstimateStores.newMemoryDriverEstimateStore();
        DriverEstimate item = DriverEstimates.newDriverEstimate("code-287", "label-499");
        store.save(item);
        DriverEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
