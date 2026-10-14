package com.acme.finance.regreport.validation.validationmapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledValidationMappingValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        ScheduledValidationMappingValueDateRangeRule rule = new ScheduledValidationMappingValueDateRangeRule(32, 80);
        ScheduledValidationMapping item = ScheduledValidationMappings.newScheduledValidationMapping("x", "y");
        item.setValueDate(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
