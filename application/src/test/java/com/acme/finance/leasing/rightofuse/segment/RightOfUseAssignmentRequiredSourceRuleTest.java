package com.acme.finance.leasing.rightofuse.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseAssignmentRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        RightOfUseAssignmentRequiredSourceRule rule = new RightOfUseAssignmentRequiredSourceRule("right of use assignment needs this field");
        RightOfUseAssignment item = RightOfUseAssignments.newRightOfUseAssignment("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
