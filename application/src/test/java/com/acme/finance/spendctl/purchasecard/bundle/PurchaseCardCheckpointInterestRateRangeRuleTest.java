package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardCheckpointInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        PurchaseCardCheckpointInterestRateRangeRule rule = new PurchaseCardCheckpointInterestRateRangeRule(7.5, 3006.7);
        PurchaseCardCheckpoint item = PurchaseCardCheckpoints.newPurchaseCardCheckpoint("x", "y");
        item.setInterestRate(3008.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
