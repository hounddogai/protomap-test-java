package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentBundleInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        CommitmentBundleInvoiceRefLengthRule rule = new CommitmentBundleInvoiceRefLengthRule(86400);
        CommitmentBundle item = CommitmentBundles.newCommitmentBundle("x", "y");
        item.setInvoiceRef("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
