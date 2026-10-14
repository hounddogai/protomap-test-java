package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionBundleCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        CashPositionBundleCostRangeRule rule = new CashPositionBundleCostRangeRule(5.6, 4780.7);
        CashPositionBundle item = CashPositionBundles.newCashPositionBundle("x", "y");
        item.setCost(4782.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
