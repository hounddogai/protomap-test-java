package com.acme.finance.leasing.paymentschedule.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleManifestRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        PaymentScheduleManifestRequiredContactEmailRule rule = new PaymentScheduleManifestRequiredContactEmailRule("payment schedule manifest needs a value");
        PaymentScheduleManifest item = PaymentScheduleManifests.newPaymentScheduleManifest("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
