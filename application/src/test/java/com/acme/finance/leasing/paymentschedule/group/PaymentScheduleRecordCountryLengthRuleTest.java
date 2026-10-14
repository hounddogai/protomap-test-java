package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleRecordCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        PaymentScheduleRecordCountryLengthRule rule = new PaymentScheduleRecordCountryLengthRule(64);
        PaymentScheduleRecord item = PaymentScheduleRecords.newPaymentScheduleRecord("x", "y");
        item.setCountry("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
