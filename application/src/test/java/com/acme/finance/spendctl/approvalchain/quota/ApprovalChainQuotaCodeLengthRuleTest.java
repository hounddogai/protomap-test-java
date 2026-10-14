package com.acme.finance.spendctl.approvalchain.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ApprovalChainQuotaCodeLengthRule rule = new ApprovalChainQuotaCodeLengthRule(80);
        ApprovalChainQuota item = ApprovalChainQuotas.newApprovalChainQuota("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
