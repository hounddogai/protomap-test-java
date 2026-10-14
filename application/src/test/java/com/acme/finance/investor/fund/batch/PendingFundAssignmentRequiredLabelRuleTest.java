package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingFundAssignmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PendingFundAssignmentRequiredLabelRule rule = new PendingFundAssignmentRequiredLabelRule("pending fund assignment needs this field");
        PendingFundAssignment item = PendingFundAssignments.newPendingFundAssignment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
