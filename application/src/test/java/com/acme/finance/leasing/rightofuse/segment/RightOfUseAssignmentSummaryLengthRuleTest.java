package com.acme.finance.leasing.rightofuse.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseAssignmentSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        RightOfUseAssignmentSummaryLengthRule rule = new RightOfUseAssignmentSummaryLengthRule(80);
        RightOfUseAssignment item = RightOfUseAssignments.newRightOfUseAssignment("x", "y");
        item.setSummary("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
