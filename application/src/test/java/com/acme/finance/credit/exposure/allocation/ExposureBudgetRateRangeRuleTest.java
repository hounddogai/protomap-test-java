package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureBudgetRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        ExposureBudgetRateRangeRule rule = new ExposureBudgetRateRangeRule(0.2, 176.8);
        ExposureBudget item = ExposureBudgets.newExposureBudget("x", "y");
        item.setRate(178.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
