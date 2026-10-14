package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPurchaseCardCheckpointTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        ManualPurchaseCardCheckpointTimezoneLengthRule rule = new ManualPurchaseCardCheckpointTimezoneLengthRule(255);
        ManualPurchaseCardCheckpoint item = ManualPurchaseCardCheckpoints.newManualPurchaseCardCheckpoint("x", "y");
        item.setTimezone("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
