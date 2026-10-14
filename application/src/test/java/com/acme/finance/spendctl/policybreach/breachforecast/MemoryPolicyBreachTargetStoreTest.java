package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachTargetStore store = PolicyBreachTargetStores.newMemoryPolicyBreachTargetStore();
        PolicyBreachTarget item = PolicyBreachTargets.newPolicyBreachTarget("code-3", "name-282");
        store.save(item);
        PolicyBreachTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
