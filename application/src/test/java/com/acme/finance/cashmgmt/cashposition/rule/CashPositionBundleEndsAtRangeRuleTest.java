package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionBundleEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        CashPositionBundleEndsAtRangeRule rule = new CashPositionBundleEndsAtRangeRule(255, 3600);
        CashPositionBundle item = CashPositionBundles.newCashPositionBundle("x", "y");
        item.setEndsAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
