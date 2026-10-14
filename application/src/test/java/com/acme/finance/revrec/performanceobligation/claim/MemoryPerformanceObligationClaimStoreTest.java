package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPerformanceObligationClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        PerformanceObligationClaimStore store = PerformanceObligationClaimStores.newMemoryPerformanceObligationClaimStore();
        PerformanceObligationClaim item = PerformanceObligationClaims.newPerformanceObligationClaim("code-570", "label-214");
        store.save(item);
        PerformanceObligationClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
