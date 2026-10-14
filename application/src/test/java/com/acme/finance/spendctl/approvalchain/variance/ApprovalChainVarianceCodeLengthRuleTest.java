package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainVarianceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ApprovalChainVarianceCodeLengthRule rule = new ApprovalChainVarianceCodeLengthRule(32);
        ApprovalChainVariance item = ApprovalChainVariances.newApprovalChainVariance("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
