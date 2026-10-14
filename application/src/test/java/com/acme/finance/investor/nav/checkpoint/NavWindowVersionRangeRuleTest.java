package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavWindowVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        NavWindowVersionRangeRule rule = new NavWindowVersionRangeRule(32, 1000);
        NavWindow item = NavWindows.newNavWindow("x", "y");
        item.setVersion(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
