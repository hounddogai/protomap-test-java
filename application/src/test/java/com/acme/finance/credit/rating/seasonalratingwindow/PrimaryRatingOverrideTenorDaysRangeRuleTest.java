package com.acme.finance.credit.rating.seasonalratingwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRatingOverrideTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        PrimaryRatingOverrideTenorDaysRangeRule rule = new PrimaryRatingOverrideTenorDaysRangeRule(64, 64);
        PrimaryRatingOverride item = PrimaryRatingOverrides.newPrimaryRatingOverride("x", "y");
        item.setTenorDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
