package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationEntryRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        ValidationEntryRequiredChannelRule rule = new ValidationEntryRequiredChannelRule("validation entry needs this field");
        ValidationEntry item = ValidationEntries.newValidationEntry("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
