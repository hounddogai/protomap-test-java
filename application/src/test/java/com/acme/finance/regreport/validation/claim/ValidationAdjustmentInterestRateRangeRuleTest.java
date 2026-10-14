package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationAdjustmentInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        ValidationAdjustmentInterestRateRangeRule rule = new ValidationAdjustmentInterestRateRangeRule(3.3, 2877.2);
        ValidationAdjustment item = ValidationAdjustments.newValidationAdjustment("x", "y");
        item.setInterestRate(2878.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
