package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRatingWindowLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        LenientRatingWindowLimitRangeRule rule = new LenientRatingWindowLimitRangeRule(64, 255);
        LenientRatingWindow item = LenientRatingWindows.newLenientRatingWindow("x", "y");
        item.setLimit(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
