package com.acme.finance.leasing.paymentschedule.schedulerequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingPaymentScheduleRequestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PendingPaymentScheduleRequestTitleLengthRule rule = new PendingPaymentScheduleRequestTitleLengthRule(32);
        PendingPaymentScheduleRequest item = PendingPaymentScheduleRequests.newPendingPaymentScheduleRequest("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
