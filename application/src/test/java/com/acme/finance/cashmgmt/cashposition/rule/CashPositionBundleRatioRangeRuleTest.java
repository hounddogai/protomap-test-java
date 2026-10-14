package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionBundleRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        CashPositionBundleRatioRangeRule rule = new CashPositionBundleRatioRangeRule(4.4, 1239.4);
        CashPositionBundle item = CashPositionBundles.newCashPositionBundle("x", "y");
        item.setRatio(1240.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
