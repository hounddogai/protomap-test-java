package com.acme.finance.fpna.planversion.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryPlanVersionDigestRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        PrimaryPlanVersionDigestRequiredReviewerRule rule = new PrimaryPlanVersionDigestRequiredReviewerRule("primary plan version digest needs this field");
        PrimaryPlanVersionDigest item = PrimaryPlanVersionDigests.newPrimaryPlanVersionDigest("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
