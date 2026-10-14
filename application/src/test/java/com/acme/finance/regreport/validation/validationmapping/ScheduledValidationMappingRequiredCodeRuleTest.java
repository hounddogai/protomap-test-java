package com.acme.finance.regreport.validation.validationmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledValidationMappingRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledValidationMappingRequiredCodeRule rule = new ScheduledValidationMappingRequiredCodeRule("scheduled validation mapping needs an entry");
        ScheduledValidationMapping item = ScheduledValidationMappings.newScheduledValidationMapping("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
