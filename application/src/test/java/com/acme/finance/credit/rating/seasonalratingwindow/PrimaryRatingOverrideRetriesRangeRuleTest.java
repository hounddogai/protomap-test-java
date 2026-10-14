package com.acme.finance.credit.rating.seasonalratingwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRatingOverrideRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        PrimaryRatingOverrideRetriesRangeRule rule = new PrimaryRatingOverrideRetriesRangeRule(16, 32);
        PrimaryRatingOverride item = PrimaryRatingOverrides.newPrimaryRatingOverride("x", "y");
        item.setRetries(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
