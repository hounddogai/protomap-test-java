package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientValidationAdjustmentAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        LenientValidationAdjustmentAmountRangeRule rule = new LenientValidationAdjustmentAmountRangeRule(1.8, 4246.8);
        LenientValidationAdjustment item = LenientValidationAdjustments.newLenientValidationAdjustment("x", "y");
        item.setAmount(4248.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
