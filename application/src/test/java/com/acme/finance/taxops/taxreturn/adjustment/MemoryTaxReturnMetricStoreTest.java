package com.acme.finance.taxops.taxreturn.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnMetricStore store = TaxReturnMetricStores.newMemoryTaxReturnMetricStore();
        TaxReturnMetric item = TaxReturnMetrics.newTaxReturnMetric("code-762", "label-595");
        store.save(item);
        TaxReturnMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
