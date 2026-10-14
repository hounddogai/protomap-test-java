package com.acme.finance.regreport.validation.validationmapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledValidationMappingGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        ScheduledValidationMappingGraceDaysRangeRule rule = new ScheduledValidationMappingGraceDaysRangeRule(64, 1000);
        ScheduledValidationMapping item = ScheduledValidationMappings.newScheduledValidationMapping("x", "y");
        item.setGraceDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
