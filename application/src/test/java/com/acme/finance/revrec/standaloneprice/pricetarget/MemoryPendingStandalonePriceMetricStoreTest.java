package com.acme.finance.revrec.standaloneprice.pricetarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingStandalonePriceMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingStandalonePriceMetricStore store = PendingStandalonePriceMetricStores.newMemoryPendingStandalonePriceMetricStore();
        PendingStandalonePriceMetric item = PendingStandalonePriceMetrics.newPendingStandalonePriceMetric("code-400", "title-663");
        store.save(item);
        PendingStandalonePriceMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
