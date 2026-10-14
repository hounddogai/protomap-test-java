package com.acme.finance.cashmgmt.sweep.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientSweepAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientSweepAssignmentCodeLengthRule rule = new LenientSweepAssignmentCodeLengthRule(120);
        LenientSweepAssignment item = LenientSweepAssignments.newLenientSweepAssignment("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
