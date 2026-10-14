package com.acme.finance.cashmgmt.sweep.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalSweepAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalSweepAssignmentCodeLengthRule rule = new GlobalSweepAssignmentCodeLengthRule(120);
        GlobalSweepAssignment item = GlobalSweepAssignments.newGlobalSweepAssignment("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
