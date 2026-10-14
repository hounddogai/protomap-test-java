package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackConsolidationTargetBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        FallbackConsolidationTargetBudgetRangeRule rule = new FallbackConsolidationTargetBudgetRangeRule(2.3, 3476.2);
        FallbackConsolidationTarget item = FallbackConsolidationTargets.newFallbackConsolidationTarget("x", "y");
        item.setBudget(3477.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
