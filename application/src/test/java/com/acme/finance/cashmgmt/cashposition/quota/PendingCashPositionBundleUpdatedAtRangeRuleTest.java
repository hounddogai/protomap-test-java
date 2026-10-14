package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCashPositionBundleUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        PendingCashPositionBundleUpdatedAtRangeRule rule = new PendingCashPositionBundleUpdatedAtRangeRule(64, 1000);
        PendingCashPositionBundle item = PendingCashPositionBundles.newPendingCashPositionBundle("x", "y");
        item.setUpdatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
