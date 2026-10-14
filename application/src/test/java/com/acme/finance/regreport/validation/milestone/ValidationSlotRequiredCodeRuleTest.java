package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ValidationSlotRequiredCodeRule rule = new ValidationSlotRequiredCodeRule("validation slot needs an entry");
        ValidationSlot item = ValidationSlots.newValidationSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
