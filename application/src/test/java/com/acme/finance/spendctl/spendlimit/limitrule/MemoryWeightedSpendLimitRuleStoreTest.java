package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedSpendLimitRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedSpendLimitRuleStore store = WeightedSpendLimitRuleStores.newMemoryWeightedSpendLimitRuleStore();
        WeightedSpendLimitRule item = WeightedSpendLimitRules.newWeightedSpendLimitRule("code-298", "label-316");
        store.save(item);
        WeightedSpendLimitRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
