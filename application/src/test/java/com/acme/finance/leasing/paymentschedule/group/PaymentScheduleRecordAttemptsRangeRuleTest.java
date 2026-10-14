package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleRecordAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        PaymentScheduleRecordAttemptsRangeRule rule = new PaymentScheduleRecordAttemptsRangeRule(32, 86400);
        PaymentScheduleRecord item = PaymentScheduleRecords.newPaymentScheduleRecord("x", "y");
        item.setAttempts(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
