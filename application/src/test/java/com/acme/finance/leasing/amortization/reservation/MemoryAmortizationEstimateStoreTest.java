package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationEstimateStore store = AmortizationEstimateStores.newMemoryAmortizationEstimateStore();
        AmortizationEstimate item = AmortizationEstimates.newAmortizationEstimate("code-962", "label-755");
        store.save(item);
        AmortizationEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
