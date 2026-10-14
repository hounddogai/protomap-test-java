package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationCycleChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        ValidationCycleChecksumLengthRule rule = new ValidationCycleChecksumLengthRule(86400);
        ValidationCycle item = ValidationCycles.newValidationCycle("x", "y");
        item.setChecksum("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
