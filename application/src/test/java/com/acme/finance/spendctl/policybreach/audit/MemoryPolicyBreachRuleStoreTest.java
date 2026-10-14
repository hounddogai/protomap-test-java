package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachRuleStore store = PolicyBreachRuleStores.newMemoryPolicyBreachRuleStore();
        PolicyBreachRule item = PolicyBreachRules.newPolicyBreachRule("code-536", "name-895");
        store.save(item);
        PolicyBreachRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
