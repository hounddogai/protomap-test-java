package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackPerformanceObligationEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackPerformanceObligationEntryStore store = FallbackPerformanceObligationEntryStores.newMemoryFallbackPerformanceObligationEntryStore();
        FallbackPerformanceObligationEntry item = FallbackPerformanceObligationEntries.newFallbackPerformanceObligationEntry("code-545", "label-526");
        store.save(item);
        FallbackPerformanceObligationEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
