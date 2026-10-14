package com.acme.finance.taxops.withholding.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingPlanRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        WithholdingPlanRequiredNameRule rule = new WithholdingPlanRequiredNameRule("withholding plan needs a value");
        WithholdingPlan item = WithholdingPlans.newWithholdingPlan("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
