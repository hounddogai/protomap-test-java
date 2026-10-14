package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundAssignmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FundAssignmentLabelLengthRule rule = new FundAssignmentLabelLengthRule(80);
        FundAssignment item = FundAssignments.newFundAssignment("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
