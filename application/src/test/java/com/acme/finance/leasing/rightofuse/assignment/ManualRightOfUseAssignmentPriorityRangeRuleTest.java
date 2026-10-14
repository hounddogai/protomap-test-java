package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRightOfUseAssignmentPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        ManualRightOfUseAssignmentPriorityRangeRule rule = new ManualRightOfUseAssignmentPriorityRangeRule(86400, 86400);
        ManualRightOfUseAssignment item = ManualRightOfUseAssignments.newManualRightOfUseAssignment("x", "y");
        item.setPriority(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
