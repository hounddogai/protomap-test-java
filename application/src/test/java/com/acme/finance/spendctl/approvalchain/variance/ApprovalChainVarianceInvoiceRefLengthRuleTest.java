package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainVarianceInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        ApprovalChainVarianceInvoiceRefLengthRule rule = new ApprovalChainVarianceInvoiceRefLengthRule(32);
        ApprovalChainVariance item = ApprovalChainVariances.newApprovalChainVariance("x", "y");
        item.setInvoiceRef("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
