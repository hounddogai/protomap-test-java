package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRatingWindowMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        LenientRatingWindowMinimumRangeRule rule = new LenientRatingWindowMinimumRangeRule(5.4, 820.4);
        LenientRatingWindow item = LenientRatingWindows.newLenientRatingWindow("x", "y");
        item.setMinimum(821.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
