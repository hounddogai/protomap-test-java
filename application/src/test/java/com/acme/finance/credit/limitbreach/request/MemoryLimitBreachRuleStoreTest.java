package com.acme.finance.credit.limitbreach.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachRuleStore store = LimitBreachRuleStores.newMemoryLimitBreachRuleStore();
        LimitBreachRule item = LimitBreachRules.newLimitBreachRule("code-6", "title-334");
        store.save(item);
        LimitBreachRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
