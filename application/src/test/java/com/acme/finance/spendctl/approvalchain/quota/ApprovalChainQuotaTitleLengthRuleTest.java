package com.acme.finance.spendctl.approvalchain.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainQuotaTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ApprovalChainQuotaTitleLengthRule rule = new ApprovalChainQuotaTitleLengthRule(64);
        ApprovalChainQuota item = ApprovalChainQuotas.newApprovalChainQuota("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
