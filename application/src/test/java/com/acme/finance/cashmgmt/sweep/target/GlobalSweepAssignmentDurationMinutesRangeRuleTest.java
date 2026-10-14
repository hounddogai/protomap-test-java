package com.acme.finance.cashmgmt.sweep.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSweepAssignmentDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        GlobalSweepAssignmentDurationMinutesRangeRule rule = new GlobalSweepAssignmentDurationMinutesRangeRule(86400, 86400);
        GlobalSweepAssignment item = GlobalSweepAssignments.newGlobalSweepAssignment("x", "y");
        item.setDurationMinutes(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
