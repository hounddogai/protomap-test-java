package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepRequestMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        SweepRequestMinimumRangeRule rule = new SweepRequestMinimumRangeRule(0.7, 1055.7);
        SweepRequest item = SweepRequests.newSweepRequest("x", "y");
        item.setMinimum(1057.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
