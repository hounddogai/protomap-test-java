package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingPlanCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingPlanCodeLengthRule rule = new FilingPlanCodeLengthRule(255);
        FilingPlan item = FilingPlans.newFilingPlan("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
