package com.acme.finance.fpna.variance.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyVarianceTargetReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        LegacyVarianceTargetReviewerLengthRule rule = new LegacyVarianceTargetReviewerLengthRule(3600);
        LegacyVarianceTarget item = LegacyVarianceTargets.newLegacyVarianceTarget("x", "y");
        item.setReviewer("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
