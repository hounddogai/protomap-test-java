package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleRecordRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        PaymentScheduleRecordRequiredCountryRule rule = new PaymentScheduleRecordRequiredCountryRule("payment schedule record needs a value");
        PaymentScheduleRecord item = PaymentScheduleRecords.newPaymentScheduleRecord("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
