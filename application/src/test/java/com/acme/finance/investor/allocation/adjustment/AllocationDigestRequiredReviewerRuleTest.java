package com.acme.finance.investor.allocation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationDigestRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        AllocationDigestRequiredReviewerRule rule = new AllocationDigestRequiredReviewerRule("allocation digest needs an entry");
        AllocationDigest item = AllocationDigests.newAllocationDigest("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
