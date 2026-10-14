package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainEstimateTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ApprovalChainEstimateTitleLengthRule rule = new ApprovalChainEstimateTitleLengthRule(80);
        ApprovalChainEstimate item = ApprovalChainEstimates.newApprovalChainEstimate("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
