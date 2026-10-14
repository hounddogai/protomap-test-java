package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentBundleRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        CommitmentBundleRequiredInvoiceRefRule rule = new CommitmentBundleRequiredInvoiceRefRule("commitment bundle needs an entry");
        CommitmentBundle item = CommitmentBundles.newCommitmentBundle("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
