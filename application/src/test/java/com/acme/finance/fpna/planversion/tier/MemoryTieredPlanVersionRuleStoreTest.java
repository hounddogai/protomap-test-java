package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredPlanVersionRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredPlanVersionRuleStore store = TieredPlanVersionRuleStores.newMemoryTieredPlanVersionRuleStore();
        TieredPlanVersionRule item = TieredPlanVersionRules.newTieredPlanVersionRule("code-503", "name-157");
        store.save(item);
        TieredPlanVersionRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
