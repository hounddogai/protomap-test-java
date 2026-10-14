package com.acme.finance.taxops.withholding.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingPlanCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WithholdingPlanCodeLengthRule rule = new WithholdingPlanCodeLengthRule(120);
        WithholdingPlan item = WithholdingPlans.newWithholdingPlan("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
