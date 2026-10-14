package com.acme.finance.investor.allocation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationDigestReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        AllocationDigestReviewerLengthRule rule = new AllocationDigestReviewerLengthRule(64);
        AllocationDigest item = AllocationDigests.newAllocationDigest("x", "y");
        item.setReviewer("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
