package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardCheckpointPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        PurchaseCardCheckpointPrincipalRangeRule rule = new PurchaseCardCheckpointPrincipalRangeRule(3.6, 1016.1);
        PurchaseCardCheckpoint item = PurchaseCardCheckpoints.newPurchaseCardCheckpoint("x", "y");
        item.setPrincipal(1017.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
