package com.acme.finance.leasing.amortization.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationAdjustmentStore store = AmortizationAdjustmentStores.newMemoryAmortizationAdjustmentStore();
        AmortizationAdjustment item = AmortizationAdjustments.newAmortizationAdjustment("code-963", "label-345");
        store.save(item);
        AmortizationAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
