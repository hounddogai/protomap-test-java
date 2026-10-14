package com.acme.finance.leasing.paymentschedule.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPaymentScheduleRequestRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        StrictPaymentScheduleRequestRequiredTimezoneRule rule = new StrictPaymentScheduleRequestRequiredTimezoneRule("strict payment schedule request needs this field");
        StrictPaymentScheduleRequest item = StrictPaymentScheduleRequests.newStrictPaymentScheduleRequest("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
