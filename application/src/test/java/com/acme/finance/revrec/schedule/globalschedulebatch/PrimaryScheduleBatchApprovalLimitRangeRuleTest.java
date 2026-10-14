package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryScheduleBatchApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        PrimaryScheduleBatchApprovalLimitRangeRule rule = new PrimaryScheduleBatchApprovalLimitRangeRule(1.5, 3369.4);
        PrimaryScheduleBatch item = PrimaryScheduleBatches.newPrimaryScheduleBatch("x", "y");
        item.setApprovalLimit(3370.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
