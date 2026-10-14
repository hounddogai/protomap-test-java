package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnWindowWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        LegacyTaxReturnWindowWindowDaysRangeRule rule = new LegacyTaxReturnWindowWindowDaysRangeRule(255, 255);
        LegacyTaxReturnWindow item = LegacyTaxReturnWindows.newLegacyTaxReturnWindow("x", "y");
        item.setWindowDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
