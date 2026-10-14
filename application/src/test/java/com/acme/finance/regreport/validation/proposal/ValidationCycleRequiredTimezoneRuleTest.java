package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationCycleRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        ValidationCycleRequiredTimezoneRule rule = new ValidationCycleRequiredTimezoneRule("validation cycle needs this field");
        ValidationCycle item = ValidationCycles.newValidationCycle("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
