package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictLeaseMilestoneRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        StrictLeaseMilestoneRatioRangeRule rule = new StrictLeaseMilestoneRatioRangeRule(9.9, 1484.6);
        StrictLeaseMilestone item = StrictLeaseMilestones.newStrictLeaseMilestone("x", "y");
        item.setRatio(1486.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
