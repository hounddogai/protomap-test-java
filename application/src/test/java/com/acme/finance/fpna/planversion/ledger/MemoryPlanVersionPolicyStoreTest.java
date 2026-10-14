package com.acme.finance.fpna.planversion.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionPolicyStore store = PlanVersionPolicyStores.newMemoryPlanVersionPolicyStore();
        PlanVersionPolicy item = PlanVersionPolicies.newPlanVersionPolicy("code-84", "name-152");
        store.save(item);
        PlanVersionPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
