package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictLeaseMilestoneEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        StrictLeaseMilestoneEndsAtRangeRule rule = new StrictLeaseMilestoneEndsAtRangeRule(120, 86400);
        StrictLeaseMilestone item = StrictLeaseMilestones.newStrictLeaseMilestone("x", "y");
        item.setEndsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
