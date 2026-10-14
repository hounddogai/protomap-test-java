package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalValidationSegmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RegionalValidationSegmentRequiredNameRule rule = new RegionalValidationSegmentRequiredNameRule("regional validation segment needs an entry");
        RegionalValidationSegment item = RegionalValidationSegments.newRegionalValidationSegment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
