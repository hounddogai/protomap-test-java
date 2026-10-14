package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseAssignmentExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        PeriodCloseAssignmentExpiresAtRangeRule rule = new PeriodCloseAssignmentExpiresAtRangeRule(16, 255);
        PeriodCloseAssignment item = PeriodCloseAssignments.newPeriodCloseAssignment("x", "y");
        item.setExpiresAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
