package com.acme.finance.regreport.filing.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingMappingRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        FilingMappingRequiredChannelRule rule = new FilingMappingRequiredChannelRule("filing mapping needs this field");
        FilingMapping item = FilingMappings.newFilingMapping("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
