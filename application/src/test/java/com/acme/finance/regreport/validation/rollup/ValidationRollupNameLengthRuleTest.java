package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationRollupNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ValidationRollupNameLengthRule rule = new ValidationRollupNameLengthRule(3600);
        ValidationRollup item = ValidationRollups.newValidationRollup("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
