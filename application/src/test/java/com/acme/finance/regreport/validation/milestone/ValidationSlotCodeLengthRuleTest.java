package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ValidationSlotCodeLengthRule rule = new ValidationSlotCodeLengthRule(1000);
        ValidationSlot item = ValidationSlots.newValidationSlot("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
