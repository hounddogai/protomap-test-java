package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyRightOfUseAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyRightOfUseAssignmentRequiredCodeRule rule = new LegacyRightOfUseAssignmentRequiredCodeRule("legacy right of use assignment needs a value");
        LegacyRightOfUseAssignment item = LegacyRightOfUseAssignments.newLegacyRightOfUseAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
