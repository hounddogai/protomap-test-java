package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRenewalMilestoneDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        RollingRenewalMilestoneDurationMinutesRangeRule rule = new RollingRenewalMilestoneDurationMinutesRangeRule(64, 86400);
        RollingRenewalMilestone item = RollingRenewalMilestones.newRollingRenewalMilestone("x", "y");
        item.setDurationMinutes(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
