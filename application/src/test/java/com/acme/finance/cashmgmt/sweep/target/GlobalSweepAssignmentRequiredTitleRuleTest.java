package com.acme.finance.cashmgmt.sweep.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalSweepAssignmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        GlobalSweepAssignmentRequiredTitleRule rule = new GlobalSweepAssignmentRequiredTitleRule("global sweep assignment needs an entry");
        GlobalSweepAssignment item = GlobalSweepAssignments.newGlobalSweepAssignment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
