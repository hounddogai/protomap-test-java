package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPlanVersionBundleScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        ManualPlanVersionBundleScoreRangeRule rule = new ManualPlanVersionBundleScoreRangeRule(0.2, 3096.6);
        ManualPlanVersionBundle item = ManualPlanVersionBundles.newManualPlanVersionBundle("x", "y");
        item.setScore(3098.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
