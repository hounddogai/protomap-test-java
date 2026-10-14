package com.acme.finance.investor.nav.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavTierRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        NavTierRequiredEntityCodeRule rule = new NavTierRequiredEntityCodeRule("nav tier needs this field");
        NavTier item = NavTiers.newNavTier("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
