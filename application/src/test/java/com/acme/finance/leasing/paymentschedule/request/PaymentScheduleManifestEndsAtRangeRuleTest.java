package com.acme.finance.leasing.paymentschedule.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleManifestEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        PaymentScheduleManifestEndsAtRangeRule rule = new PaymentScheduleManifestEndsAtRangeRule(255, 86400);
        PaymentScheduleManifest item = PaymentScheduleManifests.newPaymentScheduleManifest("x", "y");
        item.setEndsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
