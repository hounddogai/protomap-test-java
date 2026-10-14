package com.acme.finance.leasing.paymentschedule.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPaymentScheduleRequestAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        StrictPaymentScheduleRequestAttemptsRangeRule rule = new StrictPaymentScheduleRequestAttemptsRangeRule(64, 80);
        StrictPaymentScheduleRequest item = StrictPaymentScheduleRequests.newStrictPaymentScheduleRequest("x", "y");
        item.setAttempts(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
