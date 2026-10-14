package com.acme.finance.revrec.performanceobligation.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPerformanceObligationGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        PerformanceObligationGroupStore store = PerformanceObligationGroupStores.newMemoryPerformanceObligationGroupStore();
        PerformanceObligationGroup item = PerformanceObligationGroups.newPerformanceObligationGroup("code-521", "name-603");
        store.save(item);
        PerformanceObligationGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
