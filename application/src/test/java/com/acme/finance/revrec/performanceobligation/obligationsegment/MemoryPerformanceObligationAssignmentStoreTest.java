package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPerformanceObligationAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        PerformanceObligationAssignmentStore store = PerformanceObligationAssignmentStores.newMemoryPerformanceObligationAssignmentStore();
        PerformanceObligationAssignment item = PerformanceObligationAssignments.newPerformanceObligationAssignment("code-270", "name-773");
        store.save(item);
        PerformanceObligationAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
