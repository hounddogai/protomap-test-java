package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PurchaseCardCheckpointRequiredCodeRule rule = new PurchaseCardCheckpointRequiredCodeRule("purchase card checkpoint needs this field");
        PurchaseCardCheckpoint item = PurchaseCardCheckpoints.newPurchaseCardCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
