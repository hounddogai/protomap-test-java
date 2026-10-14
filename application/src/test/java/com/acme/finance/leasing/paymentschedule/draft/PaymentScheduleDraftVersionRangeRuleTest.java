package com.acme.finance.leasing.paymentschedule.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleDraftVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        PaymentScheduleDraftVersionRangeRule rule = new PaymentScheduleDraftVersionRangeRule(64, 80);
        PaymentScheduleDraft item = PaymentScheduleDrafts.newPaymentScheduleDraft("x", "y");
        item.setVersion(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
