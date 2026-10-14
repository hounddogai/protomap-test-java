package com.acme.finance.credit.exposure.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackExposureBudgetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FallbackExposureBudgetLabelLengthRule rule = new FallbackExposureBudgetLabelLengthRule(16);
        FallbackExposureBudget item = FallbackExposureBudgets.newFallbackExposureBudget("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
