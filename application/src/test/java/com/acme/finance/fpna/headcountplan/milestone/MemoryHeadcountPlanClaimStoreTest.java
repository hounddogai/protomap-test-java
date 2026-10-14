package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanClaimStore store = HeadcountPlanClaimStores.newMemoryHeadcountPlanClaimStore();
        HeadcountPlanClaim item = HeadcountPlanClaims.newHeadcountPlanClaim("code-330", "label-215");
        store.save(item);
        HeadcountPlanClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
