package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationSummaryStore store = AmortizationSummaryStores.newMemoryAmortizationSummaryStore();
        AmortizationSummary item = AmortizationSummaries.newAmortizationSummary("code-720", "label-872");
        store.save(item);
        AmortizationSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
