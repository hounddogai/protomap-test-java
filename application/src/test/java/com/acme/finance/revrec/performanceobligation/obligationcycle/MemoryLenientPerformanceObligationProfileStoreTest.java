package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientPerformanceObligationProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientPerformanceObligationProfileStore store = LenientPerformanceObligationProfileStores.newMemoryLenientPerformanceObligationProfileStore();
        LenientPerformanceObligationProfile item = LenientPerformanceObligationProfiles.newLenientPerformanceObligationProfile("code-307", "name-835");
        store.save(item);
        LenientPerformanceObligationProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
