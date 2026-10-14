package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPerformanceObligationMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        PerformanceObligationMilestoneStore store = PerformanceObligationMilestoneStores.newMemoryPerformanceObligationMilestoneStore();
        PerformanceObligationMilestone item = PerformanceObligationMilestones.newPerformanceObligationMilestone("code-274", "name-840");
        store.save(item);
        PerformanceObligationMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
