package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingAssignmentFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        AdaptiveRatingAssignmentFloorValueRangeRule rule = new AdaptiveRatingAssignmentFloorValueRangeRule(2.7, 4712.8);
        AdaptiveRatingAssignment item = AdaptiveRatingAssignments.newAdaptiveRatingAssignment("x", "y");
        item.setFloorValue(4714.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
