package com.acme.finance.credit.collateral.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCollateralBundleScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        BatchedCollateralBundleScoreRangeRule rule = new BatchedCollateralBundleScoreRangeRule(8.8, 406.0);
        BatchedCollateralBundle item = BatchedCollateralBundles.newBatchedCollateralBundle("x", "y");
        item.setScore(407.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
