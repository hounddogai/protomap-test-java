package com.acme.finance.spendctl.approvalchain.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainBundleRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        ApprovalChainBundleRequiredInvoiceRefRule rule = new ApprovalChainBundleRequiredInvoiceRefRule("approval chain bundle needs a value");
        ApprovalChainBundle item = ApprovalChainBundles.newApprovalChainBundle("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
