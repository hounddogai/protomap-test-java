package com.acme.finance.cashmgmt.forecast.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastDigestStore store = ForecastDigestStores.newMemoryForecastDigestStore();
        ForecastDigest item = ForecastDigests.newForecastDigest("code-989", "label-565");
        store.save(item);
        ForecastDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
