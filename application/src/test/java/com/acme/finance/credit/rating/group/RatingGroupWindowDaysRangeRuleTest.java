package com.acme.finance.credit.rating.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingGroupWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        RatingGroupWindowDaysRangeRule rule = new RatingGroupWindowDaysRangeRule(80, 120);
        RatingGroup item = RatingGroups.newRatingGroup("x", "y");
        item.setWindowDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
