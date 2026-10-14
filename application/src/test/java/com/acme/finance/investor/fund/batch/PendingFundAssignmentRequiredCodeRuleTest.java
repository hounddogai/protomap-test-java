package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingFundAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingFundAssignmentRequiredCodeRule rule = new PendingFundAssignmentRequiredCodeRule("pending fund assignment needs an entry");
        PendingFundAssignment item = PendingFundAssignments.newPendingFundAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
