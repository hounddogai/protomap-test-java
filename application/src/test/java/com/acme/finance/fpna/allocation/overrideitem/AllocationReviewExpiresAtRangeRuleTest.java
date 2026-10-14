package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationReviewExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        AllocationReviewExpiresAtRangeRule rule = new AllocationReviewExpiresAtRangeRule(32, 255);
        AllocationReview item = AllocationReviews.newAllocationReview("x", "y");
        item.setExpiresAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
