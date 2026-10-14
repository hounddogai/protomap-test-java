package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardCheckpointReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        PurchaseCardCheckpointReviewerLengthRule rule = new PurchaseCardCheckpointReviewerLengthRule(32);
        PurchaseCardCheckpoint item = PurchaseCardCheckpoints.newPurchaseCardCheckpoint("x", "y");
        item.setReviewer("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
