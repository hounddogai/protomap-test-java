package com.acme.finance.leasing.paymentschedule.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleDraftContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        PaymentScheduleDraftContactEmailLengthRule rule = new PaymentScheduleDraftContactEmailLengthRule(16);
        PaymentScheduleDraft item = PaymentScheduleDrafts.newPaymentScheduleDraft("x", "y");
        item.setContactEmail("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
