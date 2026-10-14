package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationScheduleExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        ValidationScheduleExpiresAtRangeRule rule = new ValidationScheduleExpiresAtRangeRule(255, 3600);
        ValidationSchedule item = ValidationSchedules.newValidationSchedule("x", "y");
        item.setExpiresAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
