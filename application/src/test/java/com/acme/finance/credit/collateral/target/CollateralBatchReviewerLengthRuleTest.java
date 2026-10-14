package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralBatchReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        CollateralBatchReviewerLengthRule rule = new CollateralBatchReviewerLengthRule(120);
        CollateralBatch item = CollateralBatches.newCollateralBatch("x", "y");
        item.setReviewer("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
