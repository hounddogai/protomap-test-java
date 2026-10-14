package com.acme.finance.leasing.rightofuse.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseAssignmentSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        RightOfUseAssignmentSourceLengthRule rule = new RightOfUseAssignmentSourceLengthRule(1000);
        RightOfUseAssignment item = RightOfUseAssignments.newRightOfUseAssignment("x", "y");
        item.setSource("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
