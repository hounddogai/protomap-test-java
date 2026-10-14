package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCashPositionBundleCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        ManualCashPositionBundleCapacityRangeRule rule = new ManualCashPositionBundleCapacityRangeRule(3600, 86400);
        ManualCashPositionBundle item = ManualCashPositionBundles.newManualCashPositionBundle("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
