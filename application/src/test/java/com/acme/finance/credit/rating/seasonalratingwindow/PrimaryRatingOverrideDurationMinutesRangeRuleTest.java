package com.acme.finance.credit.rating.seasonalratingwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRatingOverrideDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        PrimaryRatingOverrideDurationMinutesRangeRule rule = new PrimaryRatingOverrideDurationMinutesRangeRule(120, 1000);
        PrimaryRatingOverride item = PrimaryRatingOverrides.newPrimaryRatingOverride("x", "y");
        item.setDurationMinutes(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
