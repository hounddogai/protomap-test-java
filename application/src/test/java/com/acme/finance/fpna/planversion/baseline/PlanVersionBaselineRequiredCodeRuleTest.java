package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PlanVersionBaselineRequiredCodeRule rule = new PlanVersionBaselineRequiredCodeRule("plan version baseline needs an entry");
        PlanVersionBaseline item = PlanVersionBaselines.newPlanVersionBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
