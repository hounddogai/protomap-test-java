package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionBaselineApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        PlanVersionBaselineApprovalLimitRangeRule rule = new PlanVersionBaselineApprovalLimitRangeRule(1.9, 3483.2);
        PlanVersionBaseline item = PlanVersionBaselines.newPlanVersionBaseline("x", "y");
        item.setApprovalLimit(3484.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
