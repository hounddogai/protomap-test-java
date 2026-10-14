package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultNexusBatchBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        DefaultNexusBatchBudgetRangeRule rule = new DefaultNexusBatchBudgetRangeRule(3.9, 3324.6);
        DefaultNexusBatch item = DefaultNexusBatches.newDefaultNexusBatch("x", "y");
        item.setBudget(3326.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
