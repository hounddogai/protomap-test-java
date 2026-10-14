package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardCheckpointAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        PurchaseCardCheckpointAttemptsRangeRule rule = new PurchaseCardCheckpointAttemptsRangeRule(16, 80);
        PurchaseCardCheckpoint item = PurchaseCardCheckpoints.newPurchaseCardCheckpoint("x", "y");
        item.setAttempts(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
