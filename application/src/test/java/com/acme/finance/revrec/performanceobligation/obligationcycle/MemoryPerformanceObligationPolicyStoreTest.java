package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPerformanceObligationPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        PerformanceObligationPolicyStore store = PerformanceObligationPolicyStores.newMemoryPerformanceObligationPolicyStore();
        PerformanceObligationPolicy item = PerformanceObligationPolicies.newPerformanceObligationPolicy("code-22", "name-537");
        store.save(item);
        PerformanceObligationPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
