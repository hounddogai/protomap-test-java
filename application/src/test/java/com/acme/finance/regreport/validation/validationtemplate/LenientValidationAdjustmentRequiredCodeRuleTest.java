package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientValidationAdjustmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientValidationAdjustmentRequiredCodeRule rule = new LenientValidationAdjustmentRequiredCodeRule("lenient validation adjustment needs this field");
        LenientValidationAdjustment item = LenientValidationAdjustments.newLenientValidationAdjustment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
