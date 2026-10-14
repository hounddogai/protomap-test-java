package com.acme.finance.investor.nav.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavDigestRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        NavDigestRequiredCostCenterRule rule = new NavDigestRequiredCostCenterRule("nav digest needs this field");
        NavDigest item = NavDigests.newNavDigest("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
