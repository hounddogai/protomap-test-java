package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FundAssignmentRequiredCodeRule rule = new FundAssignmentRequiredCodeRule("fund assignment needs an entry");
        FundAssignment item = FundAssignments.newFundAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
