package com.acme.finance.cashmgmt.sweep.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalSweepAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalSweepAssignmentRequiredCodeRule rule = new GlobalSweepAssignmentRequiredCodeRule("global sweep assignment needs an entry");
        GlobalSweepAssignment item = GlobalSweepAssignments.newGlobalSweepAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
