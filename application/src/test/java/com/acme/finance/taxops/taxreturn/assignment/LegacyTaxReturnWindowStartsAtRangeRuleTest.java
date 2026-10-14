package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnWindowStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        LegacyTaxReturnWindowStartsAtRangeRule rule = new LegacyTaxReturnWindowStartsAtRangeRule(120, 86400);
        LegacyTaxReturnWindow item = LegacyTaxReturnWindows.newLegacyTaxReturnWindow("x", "y");
        item.setStartsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
