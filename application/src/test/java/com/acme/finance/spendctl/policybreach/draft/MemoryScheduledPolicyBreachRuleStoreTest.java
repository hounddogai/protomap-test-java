package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledPolicyBreachRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledPolicyBreachRuleStore store = ScheduledPolicyBreachRuleStores.newMemoryScheduledPolicyBreachRuleStore();
        ScheduledPolicyBreachRule item = ScheduledPolicyBreachRules.newScheduledPolicyBreachRule("code-340", "label-120");
        store.save(item);
        ScheduledPolicyBreachRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
