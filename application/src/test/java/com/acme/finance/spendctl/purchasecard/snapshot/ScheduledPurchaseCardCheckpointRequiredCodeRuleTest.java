package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPurchaseCardCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledPurchaseCardCheckpointRequiredCodeRule rule = new ScheduledPurchaseCardCheckpointRequiredCodeRule("scheduled purchase card checkpoint needs a value");
        ScheduledPurchaseCardCheckpoint item = ScheduledPurchaseCardCheckpoints.newScheduledPurchaseCardCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
