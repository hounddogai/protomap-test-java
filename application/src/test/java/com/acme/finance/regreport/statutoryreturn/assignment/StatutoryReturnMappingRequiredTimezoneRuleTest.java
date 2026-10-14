package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnMappingRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        StatutoryReturnMappingRequiredTimezoneRule rule = new StatutoryReturnMappingRequiredTimezoneRule("statutory return mapping needs an entry");
        StatutoryReturnMapping item = StatutoryReturnMappings.newStatutoryReturnMapping("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
