package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureBudgetEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        ExposureBudgetEndsAtRangeRule rule = new ExposureBudgetEndsAtRangeRule(16, 64);
        ExposureBudget item = ExposureBudgets.newExposureBudget("x", "y");
        item.setEndsAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
