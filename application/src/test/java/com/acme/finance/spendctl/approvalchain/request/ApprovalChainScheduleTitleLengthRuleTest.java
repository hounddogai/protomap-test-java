package com.acme.finance.spendctl.approvalchain.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainScheduleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ApprovalChainScheduleTitleLengthRule rule = new ApprovalChainScheduleTitleLengthRule(120);
        ApprovalChainSchedule item = ApprovalChainSchedules.newApprovalChainSchedule("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
