package com.acme.finance.regreport.validation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredValidationSegmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TieredValidationSegmentRequiredNameRule rule = new TieredValidationSegmentRequiredNameRule("tiered validation segment needs a value");
        TieredValidationSegment item = TieredValidationSegments.newTieredValidationSegment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
