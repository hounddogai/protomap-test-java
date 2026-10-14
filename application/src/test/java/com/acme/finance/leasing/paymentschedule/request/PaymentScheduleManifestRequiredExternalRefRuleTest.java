package com.acme.finance.leasing.paymentschedule.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleManifestRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        PaymentScheduleManifestRequiredExternalRefRule rule = new PaymentScheduleManifestRequiredExternalRefRule("payment schedule manifest needs this field");
        PaymentScheduleManifest item = PaymentScheduleManifests.newPaymentScheduleManifest("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
