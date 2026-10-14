package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingFundAssignmentCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        PendingFundAssignmentCreatedAtRangeRule rule = new PendingFundAssignmentCreatedAtRangeRule(32, 1000);
        PendingFundAssignment item = PendingFundAssignments.newPendingFundAssignment("x", "y");
        item.setCreatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
