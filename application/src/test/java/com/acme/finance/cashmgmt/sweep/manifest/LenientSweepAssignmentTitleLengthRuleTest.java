package com.acme.finance.cashmgmt.sweep.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientSweepAssignmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LenientSweepAssignmentTitleLengthRule rule = new LenientSweepAssignmentTitleLengthRule(80);
        LenientSweepAssignment item = LenientSweepAssignments.newLenientSweepAssignment("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
