package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationReviewBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        AllocationReviewBookingDateRangeRule rule = new AllocationReviewBookingDateRangeRule(16, 64);
        AllocationReview item = AllocationReviews.newAllocationReview("x", "y");
        item.setBookingDate(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
