package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPurchaseCardCheckpointInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        ScheduledPurchaseCardCheckpointInterestRateRangeRule rule = new ScheduledPurchaseCardCheckpointInterestRateRangeRule(6.2, 4993.5);
        ScheduledPurchaseCardCheckpoint item = ScheduledPurchaseCardCheckpoints.newScheduledPurchaseCardCheckpoint("x", "y");
        item.setInterestRate(4995.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
