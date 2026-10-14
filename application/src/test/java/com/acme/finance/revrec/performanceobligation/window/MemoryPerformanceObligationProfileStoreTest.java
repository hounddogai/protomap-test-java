package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPerformanceObligationProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        PerformanceObligationProfileStore store = PerformanceObligationProfileStores.newMemoryPerformanceObligationProfileStore();
        PerformanceObligationProfile item = PerformanceObligationProfiles.newPerformanceObligationProfile("code-554", "title-886");
        store.save(item);
        PerformanceObligationProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
