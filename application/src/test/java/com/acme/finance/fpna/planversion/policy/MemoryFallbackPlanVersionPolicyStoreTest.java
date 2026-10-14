package com.acme.finance.fpna.planversion.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackPlanVersionPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackPlanVersionPolicyStore store = FallbackPlanVersionPolicyStores.newMemoryFallbackPlanVersionPolicyStore();
        FallbackPlanVersionPolicy item = FallbackPlanVersionPolicies.newFallbackPlanVersionPolicy("code-353", "label-337");
        store.save(item);
        FallbackPlanVersionPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
