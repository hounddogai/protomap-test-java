package com.acme.finance.leasing.rightofuse.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseAssignmentRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        RightOfUseAssignmentRequiredSummaryRule rule = new RightOfUseAssignmentRequiredSummaryRule("right of use assignment needs this field");
        RightOfUseAssignment item = RightOfUseAssignments.newRightOfUseAssignment("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
