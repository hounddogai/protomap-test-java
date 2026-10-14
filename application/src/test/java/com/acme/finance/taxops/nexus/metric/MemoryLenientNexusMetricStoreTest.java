package com.acme.finance.taxops.nexus.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientNexusMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientNexusMetricStore store = LenientNexusMetricStores.newMemoryLenientNexusMetricStore();
        LenientNexusMetric item = LenientNexusMetrics.newLenientNexusMetric("code-60", "label-347");
        store.save(item);
        LenientNexusMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
