package com.acme.finance.regreport.statutoryreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnMetricStore store = StatutoryReturnMetricStores.newMemoryStatutoryReturnMetricStore();
        StatutoryReturnMetric item = StatutoryReturnMetrics.newStatutoryReturnMetric("code-240", "title-605");
        store.save(item);
        StatutoryReturnMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
