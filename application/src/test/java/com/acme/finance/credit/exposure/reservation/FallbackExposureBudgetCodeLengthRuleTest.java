package com.acme.finance.credit.exposure.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackExposureBudgetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackExposureBudgetCodeLengthRule rule = new FallbackExposureBudgetCodeLengthRule(16);
        FallbackExposureBudget item = FallbackExposureBudgets.newFallbackExposureBudget("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
