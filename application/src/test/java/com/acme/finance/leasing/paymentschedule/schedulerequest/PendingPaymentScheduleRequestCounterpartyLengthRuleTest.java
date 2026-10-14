package com.acme.finance.leasing.paymentschedule.schedulerequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingPaymentScheduleRequestCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        PendingPaymentScheduleRequestCounterpartyLengthRule rule = new PendingPaymentScheduleRequestCounterpartyLengthRule(1000);
        PendingPaymentScheduleRequest item = PendingPaymentScheduleRequests.newPendingPaymentScheduleRequest("x", "y");
        item.setCounterparty("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
