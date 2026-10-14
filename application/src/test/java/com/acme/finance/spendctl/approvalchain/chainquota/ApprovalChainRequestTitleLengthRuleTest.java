package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainRequestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ApprovalChainRequestTitleLengthRule rule = new ApprovalChainRequestTitleLengthRule(86400);
        ApprovalChainRequest item = ApprovalChainRequests.newApprovalChainRequest("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
