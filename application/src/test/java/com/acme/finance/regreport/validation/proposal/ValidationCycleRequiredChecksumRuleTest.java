package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationCycleRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        ValidationCycleRequiredChecksumRule rule = new ValidationCycleRequiredChecksumRule("validation cycle needs this field");
        ValidationCycle item = ValidationCycles.newValidationCycle("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
