package com.acme.finance.leasing.paymentschedule.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleRecordSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        ScheduledPaymentScheduleRecordSourceLengthRule rule = new ScheduledPaymentScheduleRecordSourceLengthRule(16);
        ScheduledPaymentScheduleRecord item = ScheduledPaymentScheduleRecords.newScheduledPaymentScheduleRecord("x", "y");
        item.setSource("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
