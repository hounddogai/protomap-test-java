package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCashPositionBundleRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        ManualCashPositionBundleRetriesRangeRule rule = new ManualCashPositionBundleRetriesRangeRule(120, 255);
        ManualCashPositionBundle item = ManualCashPositionBundles.newManualCashPositionBundle("x", "y");
        item.setRetries(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
