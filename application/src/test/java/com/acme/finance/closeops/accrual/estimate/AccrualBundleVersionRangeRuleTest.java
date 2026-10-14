package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualBundleVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        AccrualBundleVersionRangeRule rule = new AccrualBundleVersionRangeRule(3600, 86400);
        AccrualBundle item = AccrualBundles.newAccrualBundle("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
