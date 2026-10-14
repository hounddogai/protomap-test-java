package com.acme.finance.leasing.paymentschedule.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPaymentScheduleRequestTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        StrictPaymentScheduleRequestTimezoneLengthRule rule = new StrictPaymentScheduleRequestTimezoneLengthRule(80);
        StrictPaymentScheduleRequest item = StrictPaymentScheduleRequests.newStrictPaymentScheduleRequest("x", "y");
        item.setTimezone("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
