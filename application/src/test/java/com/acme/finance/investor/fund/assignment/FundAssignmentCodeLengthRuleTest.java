package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FundAssignmentCodeLengthRule rule = new FundAssignmentCodeLengthRule(64);
        FundAssignment item = FundAssignments.newFundAssignment("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
