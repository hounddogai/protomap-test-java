package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationReviewRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AllocationReviewRequiredTitleRule rule = new AllocationReviewRequiredTitleRule("allocation review needs an entry");
        AllocationReview item = AllocationReviews.newAllocationReview("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
