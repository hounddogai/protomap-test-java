package com.acme.finance.closeops.consolidation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationPlanRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        ConsolidationPlanRegionLengthRule rule = new ConsolidationPlanRegionLengthRule(3600);
        ConsolidationPlan item = ConsolidationPlans.newConsolidationPlan("x", "y");
        item.setRegion("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
