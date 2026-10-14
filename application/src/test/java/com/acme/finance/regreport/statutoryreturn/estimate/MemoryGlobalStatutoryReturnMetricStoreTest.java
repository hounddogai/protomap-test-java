package com.acme.finance.regreport.statutoryreturn.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalStatutoryReturnMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalStatutoryReturnMetricStore store = GlobalStatutoryReturnMetricStores.newMemoryGlobalStatutoryReturnMetricStore();
        GlobalStatutoryReturnMetric item = GlobalStatutoryReturnMetrics.newGlobalStatutoryReturnMetric("code-332", "label-771");
        store.save(item);
        GlobalStatutoryReturnMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
