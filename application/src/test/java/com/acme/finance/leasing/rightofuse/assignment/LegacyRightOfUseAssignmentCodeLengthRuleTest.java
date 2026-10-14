package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyRightOfUseAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyRightOfUseAssignmentCodeLengthRule rule = new LegacyRightOfUseAssignmentCodeLengthRule(120);
        LegacyRightOfUseAssignment item = LegacyRightOfUseAssignments.newLegacyRightOfUseAssignment("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
