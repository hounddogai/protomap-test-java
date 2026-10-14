package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCashPositionBundleMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        PendingCashPositionBundleMaximumRangeRule rule = new PendingCashPositionBundleMaximumRangeRule(7.0, 4297.0);
        PendingCashPositionBundle item = PendingCashPositionBundles.newPendingCashPositionBundle("x", "y");
        item.setMaximum(4298.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
