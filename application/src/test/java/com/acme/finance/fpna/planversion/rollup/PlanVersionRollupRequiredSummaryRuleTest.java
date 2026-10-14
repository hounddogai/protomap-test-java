package com.acme.finance.fpna.planversion.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionRollupRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        PlanVersionRollupRequiredSummaryRule rule = new PlanVersionRollupRequiredSummaryRule("plan version rollup needs this field");
        PlanVersionRollup item = PlanVersionRollups.newPlanVersionRollup("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
