package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientValidationAdjustmentVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        LenientValidationAdjustmentVersionRangeRule rule = new LenientValidationAdjustmentVersionRangeRule(80, 80);
        LenientValidationAdjustment item = LenientValidationAdjustments.newLenientValidationAdjustment("x", "y");
        item.setVersion(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
