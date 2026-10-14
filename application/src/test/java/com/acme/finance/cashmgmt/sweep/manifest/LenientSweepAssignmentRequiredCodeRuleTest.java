package com.acme.finance.cashmgmt.sweep.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientSweepAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientSweepAssignmentRequiredCodeRule rule = new LenientSweepAssignmentRequiredCodeRule("lenient sweep assignment needs a value");
        LenientSweepAssignment item = LenientSweepAssignments.newLenientSweepAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
