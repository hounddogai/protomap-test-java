package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationSlotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ValidationSlotRequiredNameRule rule = new ValidationSlotRequiredNameRule("validation slot needs this field");
        ValidationSlot item = ValidationSlots.newValidationSlot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
