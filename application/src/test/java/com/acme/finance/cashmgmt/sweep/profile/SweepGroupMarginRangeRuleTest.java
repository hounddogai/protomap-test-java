package com.acme.finance.cashmgmt.sweep.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepGroupMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        SweepGroupMarginRangeRule rule = new SweepGroupMarginRangeRule(5.1, 1682.9);
        SweepGroup item = SweepGroups.newSweepGroup("x", "y");
        item.setMargin(1684.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
