package com.acme.finance.closeops.consolidation.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationPlanStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        ConsolidationPlanStartsAtRangeRule rule = new ConsolidationPlanStartsAtRangeRule(1000, 1000);
        ConsolidationPlan item = ConsolidationPlans.newConsolidationPlan("x", "y");
        item.setStartsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
