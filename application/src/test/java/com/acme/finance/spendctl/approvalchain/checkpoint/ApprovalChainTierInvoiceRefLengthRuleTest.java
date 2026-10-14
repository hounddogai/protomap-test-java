package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainTierInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        ApprovalChainTierInvoiceRefLengthRule rule = new ApprovalChainTierInvoiceRefLengthRule(255);
        ApprovalChainTier item = ApprovalChainTiers.newApprovalChainTier("x", "y");
        item.setInvoiceRef("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
