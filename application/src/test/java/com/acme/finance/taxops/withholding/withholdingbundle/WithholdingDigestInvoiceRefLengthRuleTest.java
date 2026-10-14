package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingDigestInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        WithholdingDigestInvoiceRefLengthRule rule = new WithholdingDigestInvoiceRefLengthRule(80);
        WithholdingDigest item = WithholdingDigests.newWithholdingDigest("x", "y");
        item.setInvoiceRef("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
