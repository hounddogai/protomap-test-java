package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnWindowRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        LegacyTaxReturnWindowRequiredSegmentRule rule = new LegacyTaxReturnWindowRequiredSegmentRule("legacy tax return window needs an entry");
        LegacyTaxReturnWindow item = LegacyTaxReturnWindows.newLegacyTaxReturnWindow("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
