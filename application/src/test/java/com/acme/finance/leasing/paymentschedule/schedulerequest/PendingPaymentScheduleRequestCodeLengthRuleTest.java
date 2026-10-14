package com.acme.finance.leasing.paymentschedule.schedulerequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingPaymentScheduleRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingPaymentScheduleRequestCodeLengthRule rule = new PendingPaymentScheduleRequestCodeLengthRule(3600);
        PendingPaymentScheduleRequest item = PendingPaymentScheduleRequests.newPendingPaymentScheduleRequest("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
