package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationVarianceStore store = AmortizationVarianceStores.newMemoryAmortizationVarianceStore();
        AmortizationVariance item = AmortizationVariances.newAmortizationVariance("code-955", "name-28");
        store.save(item);
        AmortizationVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
