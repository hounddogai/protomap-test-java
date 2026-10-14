package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualRightOfUseAssignmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ManualRightOfUseAssignmentTitleLengthRule rule = new ManualRightOfUseAssignmentTitleLengthRule(120);
        ManualRightOfUseAssignment item = ManualRightOfUseAssignments.newManualRightOfUseAssignment("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
