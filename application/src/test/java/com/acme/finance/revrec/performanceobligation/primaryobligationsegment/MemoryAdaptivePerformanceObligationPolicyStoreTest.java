package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptivePerformanceObligationPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptivePerformanceObligationPolicyStore store = AdaptivePerformanceObligationPolicyStores.newMemoryAdaptivePerformanceObligationPolicyStore();
        AdaptivePerformanceObligationPolicy item = AdaptivePerformanceObligationPolicies.newAdaptivePerformanceObligationPolicy("code-47", "label-61");
        store.save(item);
        AdaptivePerformanceObligationPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
