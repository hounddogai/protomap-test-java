package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualPerformanceObligationEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualPerformanceObligationEntryStore store = ManualPerformanceObligationEntryStores.newMemoryManualPerformanceObligationEntryStore();
        ManualPerformanceObligationEntry item = ManualPerformanceObligationEntries.newManualPerformanceObligationEntry("code-502", "label-39");
        store.save(item);
        ManualPerformanceObligationEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
