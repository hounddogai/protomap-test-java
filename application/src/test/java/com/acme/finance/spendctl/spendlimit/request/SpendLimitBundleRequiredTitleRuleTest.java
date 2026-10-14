package com.acme.finance.spendctl.spendlimit.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitBundleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SpendLimitBundleRequiredTitleRule rule = new SpendLimitBundleRequiredTitleRule("spend limit bundle needs an entry");
        SpendLimitBundle item = SpendLimitBundles.newSpendLimitBundle("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
