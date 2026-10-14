package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRightOfUseAssignmentBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        ManualRightOfUseAssignmentBookingDateRangeRule rule = new ManualRightOfUseAssignmentBookingDateRangeRule(32, 80);
        ManualRightOfUseAssignment item = ManualRightOfUseAssignments.newManualRightOfUseAssignment("x", "y");
        item.setBookingDate(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
