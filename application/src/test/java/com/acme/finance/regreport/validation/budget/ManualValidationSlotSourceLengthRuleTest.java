package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualValidationSlotSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        ManualValidationSlotSourceLengthRule rule = new ManualValidationSlotSourceLengthRule(1000);
        ManualValidationSlot item = ManualValidationSlots.newManualValidationSlot("x", "y");
        item.setSource("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
