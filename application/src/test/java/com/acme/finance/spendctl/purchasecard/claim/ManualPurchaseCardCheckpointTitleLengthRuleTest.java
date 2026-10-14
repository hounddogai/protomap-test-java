package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPurchaseCardCheckpointTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ManualPurchaseCardCheckpointTitleLengthRule rule = new ManualPurchaseCardCheckpointTitleLengthRule(64);
        ManualPurchaseCardCheckpoint item = ManualPurchaseCardCheckpoints.newManualPurchaseCardCheckpoint("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
