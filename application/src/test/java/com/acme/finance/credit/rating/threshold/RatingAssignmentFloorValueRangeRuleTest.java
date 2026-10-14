package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingAssignmentFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        RatingAssignmentFloorValueRangeRule rule = new RatingAssignmentFloorValueRangeRule(4.4, 4427.5);
        RatingAssignment item = RatingAssignments.newRatingAssignment("x", "y");
        item.setFloorValue(4429.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
