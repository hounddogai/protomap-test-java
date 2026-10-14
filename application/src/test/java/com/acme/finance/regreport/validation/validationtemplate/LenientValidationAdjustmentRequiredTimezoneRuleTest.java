package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientValidationAdjustmentRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        LenientValidationAdjustmentRequiredTimezoneRule rule = new LenientValidationAdjustmentRequiredTimezoneRule("lenient validation adjustment needs a value");
        LenientValidationAdjustment item = LenientValidationAdjustments.newLenientValidationAdjustment("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
