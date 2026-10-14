package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingAmortizationVarianceInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        PendingAmortizationVarianceInvoiceRefLengthRule rule = new PendingAmortizationVarianceInvoiceRefLengthRule(64);
        PendingAmortizationVariance item = PendingAmortizationVariances.newPendingAmortizationVariance("x", "y");
        item.setInvoiceRef("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
