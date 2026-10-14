package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationEntryRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ValidationEntryRequiredLabelRule rule = new ValidationEntryRequiredLabelRule("validation entry needs an entry");
        ValidationEntry item = ValidationEntries.newValidationEntry("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
