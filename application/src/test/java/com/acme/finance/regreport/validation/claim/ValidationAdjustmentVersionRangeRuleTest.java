package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationAdjustmentVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        ValidationAdjustmentVersionRangeRule rule = new ValidationAdjustmentVersionRangeRule(255, 3600);
        ValidationAdjustment item = ValidationAdjustments.newValidationAdjustment("x", "y");
        item.setVersion(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
