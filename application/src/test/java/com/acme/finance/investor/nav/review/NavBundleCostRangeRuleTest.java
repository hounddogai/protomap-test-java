package com.acme.finance.investor.nav.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavBundleCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        NavBundleCostRangeRule rule = new NavBundleCostRangeRule(7.6, 4043.6);
        NavBundle item = NavBundles.newNavBundle("x", "y");
        item.setCost(4045.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
