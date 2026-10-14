package com.acme.finance.leasing.rightofuse.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RightOfUseAssignmentCodeLengthRule rule = new RightOfUseAssignmentCodeLengthRule(120);
        RightOfUseAssignment item = RightOfUseAssignments.newRightOfUseAssignment("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
