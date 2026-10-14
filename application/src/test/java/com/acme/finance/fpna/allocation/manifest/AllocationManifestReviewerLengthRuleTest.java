package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationManifestReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        AllocationManifestReviewerLengthRule rule = new AllocationManifestReviewerLengthRule(64);
        AllocationManifest item = AllocationManifests.newAllocationManifest("x", "y");
        item.setReviewer("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
