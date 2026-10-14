package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyFundMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyFundMetricStore store = LegacyFundMetricStores.newMemoryLegacyFundMetricStore();
        LegacyFundMetric item = LegacyFundMetrics.newLegacyFundMetric("code-188", "title-660");
        store.save(item);
        LegacyFundMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
