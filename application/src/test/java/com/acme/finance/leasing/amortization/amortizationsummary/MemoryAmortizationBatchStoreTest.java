package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationBatchStore store = AmortizationBatchStores.newMemoryAmortizationBatchStore();
        AmortizationBatch item = AmortizationBatches.newAmortizationBatch("code-607", "title-196");
        store.save(item);
        AmortizationBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
