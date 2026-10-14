package com.acme.finance.taxops.taxlot.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotMetricStore store = TaxLotMetricStores.newMemoryTaxLotMetricStore();
        TaxLotMetric item = TaxLotMetrics.newTaxLotMetric("code-558", "name-523");
        store.save(item);
        TaxLotMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
