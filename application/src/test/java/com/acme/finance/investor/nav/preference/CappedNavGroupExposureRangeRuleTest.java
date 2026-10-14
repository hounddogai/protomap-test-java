package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedNavGroupExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        CappedNavGroupExposureRangeRule rule = new CappedNavGroupExposureRangeRule(3.0, 1670.6);
        CappedNavGroup item = CappedNavGroups.newCappedNavGroup("x", "y");
        item.setExposure(1672.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
