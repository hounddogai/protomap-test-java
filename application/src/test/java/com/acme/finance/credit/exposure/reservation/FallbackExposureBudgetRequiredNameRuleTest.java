package com.acme.finance.credit.exposure.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackExposureBudgetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FallbackExposureBudgetRequiredNameRule rule = new FallbackExposureBudgetRequiredNameRule("fallback exposure budget needs this field");
        FallbackExposureBudget item = FallbackExposureBudgets.newFallbackExposureBudget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
