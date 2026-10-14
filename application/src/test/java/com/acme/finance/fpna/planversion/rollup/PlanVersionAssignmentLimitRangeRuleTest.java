package com.acme.finance.fpna.planversion.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionAssignmentLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        PlanVersionAssignmentLimitRangeRule rule = new PlanVersionAssignmentLimitRangeRule(64, 86400);
        PlanVersionAssignment item = PlanVersionAssignments.newPlanVersionAssignment("x", "y");
        item.setLimit(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
