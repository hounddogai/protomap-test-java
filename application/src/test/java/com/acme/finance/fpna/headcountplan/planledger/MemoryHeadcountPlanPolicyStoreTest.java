package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanPolicyStore store = HeadcountPlanPolicyStores.newMemoryHeadcountPlanPolicyStore();
        HeadcountPlanPolicy item = HeadcountPlanPolicies.newHeadcountPlanPolicy("code-891", "title-224");
        store.save(item);
        HeadcountPlanPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
