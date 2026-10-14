package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCashPositionBundleInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        PendingCashPositionBundleInterestRateRangeRule rule = new PendingCashPositionBundleInterestRateRangeRule(0.8, 4529.6);
        PendingCashPositionBundle item = PendingCashPositionBundles.newPendingCashPositionBundle("x", "y");
        item.setInterestRate(4531.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
