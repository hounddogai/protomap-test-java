package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachTierStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachTierStore store = PolicyBreachTierStores.newMemoryPolicyBreachTierStore();
        PolicyBreachTier item = PolicyBreachTiers.newPolicyBreachTier("code-722", "label-662");
        store.save(item);
        PolicyBreachTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
