package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyPerformanceObligationPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyPerformanceObligationPreferenceStore store = LegacyPerformanceObligationPreferenceStores.newMemoryLegacyPerformanceObligationPreferenceStore();
        LegacyPerformanceObligationPreference item = LegacyPerformanceObligationPreferences.newLegacyPerformanceObligationPreference("code-774", "name-232");
        store.save(item);
        LegacyPerformanceObligationPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
