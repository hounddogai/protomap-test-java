package com.acme.finance.closeops.periodclose.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseBundleRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        PeriodCloseBundleRequiredRegionRule rule = new PeriodCloseBundleRequiredRegionRule("period close bundle needs an entry");
        PeriodCloseBundle item = PeriodCloseBundles.newPeriodCloseBundle("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
