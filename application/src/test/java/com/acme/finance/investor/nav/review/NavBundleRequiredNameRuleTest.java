package com.acme.finance.investor.nav.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavBundleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        NavBundleRequiredNameRule rule = new NavBundleRequiredNameRule("nav bundle needs an entry");
        NavBundle item = NavBundles.newNavBundle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
