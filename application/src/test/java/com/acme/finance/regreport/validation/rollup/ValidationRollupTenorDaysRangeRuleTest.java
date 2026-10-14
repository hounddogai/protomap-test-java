package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationRollupTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        ValidationRollupTenorDaysRangeRule rule = new ValidationRollupTenorDaysRangeRule(16, 86400);
        ValidationRollup item = ValidationRollups.newValidationRollup("x", "y");
        item.setTenorDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
