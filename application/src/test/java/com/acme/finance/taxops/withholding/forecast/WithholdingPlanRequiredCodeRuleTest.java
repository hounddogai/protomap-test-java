package com.acme.finance.taxops.withholding.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingPlanRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WithholdingPlanRequiredCodeRule rule = new WithholdingPlanRequiredCodeRule("withholding plan needs a value");
        WithholdingPlan item = WithholdingPlans.newWithholdingPlan("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
