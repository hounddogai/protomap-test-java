package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingMappingRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        WithholdingMappingRequiredTimezoneRule rule = new WithholdingMappingRequiredTimezoneRule("withholding mapping needs an entry");
        WithholdingMapping item = WithholdingMappings.newWithholdingMapping("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
