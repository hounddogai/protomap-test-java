package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardCheckpointRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        PurchaseCardCheckpointRequiredReviewerRule rule = new PurchaseCardCheckpointRequiredReviewerRule("purchase card checkpoint needs an entry");
        PurchaseCardCheckpoint item = PurchaseCardCheckpoints.newPurchaseCardCheckpoint("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
