package com.acme.finance.credit.rating.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingGroupFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        RatingGroupFloorValueRangeRule rule = new RatingGroupFloorValueRangeRule(6.1, 4013.3);
        RatingGroup item = RatingGroups.newRatingGroup("x", "y");
        item.setFloorValue(4014.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
