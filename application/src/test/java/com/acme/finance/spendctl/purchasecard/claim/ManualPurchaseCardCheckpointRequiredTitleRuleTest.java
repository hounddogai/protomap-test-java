package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPurchaseCardCheckpointRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ManualPurchaseCardCheckpointRequiredTitleRule rule = new ManualPurchaseCardCheckpointRequiredTitleRule("manual purchase card checkpoint needs a value");
        ManualPurchaseCardCheckpoint item = ManualPurchaseCardCheckpoints.newManualPurchaseCardCheckpoint("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
