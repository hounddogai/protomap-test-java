package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitRuleStore store = SpendLimitRuleStores.newMemorySpendLimitRuleStore();
        SpendLimitRule item = SpendLimitRules.newSpendLimitRule("code-940", "name-495");
        store.save(item);
        SpendLimitRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
