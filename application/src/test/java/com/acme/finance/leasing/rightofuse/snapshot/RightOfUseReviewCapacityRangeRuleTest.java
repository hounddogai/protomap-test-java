package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseReviewCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        RightOfUseReviewCapacityRangeRule rule = new RightOfUseReviewCapacityRangeRule(32, 1000);
        RightOfUseReview item = RightOfUseReviews.newRightOfUseReview("x", "y");
        item.setCapacity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
