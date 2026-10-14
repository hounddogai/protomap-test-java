package com.acme.finance.taxops.withholding.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingPlanRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        WithholdingPlanRequiredSummaryRule rule = new WithholdingPlanRequiredSummaryRule("withholding plan needs a value");
        WithholdingPlan item = WithholdingPlans.newWithholdingPlan("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
