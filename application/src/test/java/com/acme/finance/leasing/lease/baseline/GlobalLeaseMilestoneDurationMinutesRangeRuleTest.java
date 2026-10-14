package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLeaseMilestoneDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        GlobalLeaseMilestoneDurationMinutesRangeRule rule = new GlobalLeaseMilestoneDurationMinutesRangeRule(3600, 86400);
        GlobalLeaseMilestone item = GlobalLeaseMilestones.newGlobalLeaseMilestone("x", "y");
        item.setDurationMinutes(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
