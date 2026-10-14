package com.acme.finance.credit.covenant.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCovenantScoreTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        LegacyCovenantScoreTenorDaysRangeRule rule = new LegacyCovenantScoreTenorDaysRangeRule(32, 255);
        LegacyCovenantScore item = LegacyCovenantScores.newLegacyCovenantScore("x", "y");
        item.setTenorDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
