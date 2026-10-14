package com.acme.finance.fpna.variance.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyVarianceTargetRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        LegacyVarianceTargetRequiredReviewerRule rule = new LegacyVarianceTargetRequiredReviewerRule("legacy variance target needs a value");
        LegacyVarianceTarget item = LegacyVarianceTargets.newLegacyVarianceTarget("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
