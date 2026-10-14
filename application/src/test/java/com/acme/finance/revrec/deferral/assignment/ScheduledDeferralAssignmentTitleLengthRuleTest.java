package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledDeferralAssignmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ScheduledDeferralAssignmentTitleLengthRule rule = new ScheduledDeferralAssignmentTitleLengthRule(16);
        ScheduledDeferralAssignment item = ScheduledDeferralAssignments.newScheduledDeferralAssignment("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
