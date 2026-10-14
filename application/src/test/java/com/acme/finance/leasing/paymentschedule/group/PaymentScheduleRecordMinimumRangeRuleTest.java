package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleRecordMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        PaymentScheduleRecordMinimumRangeRule rule = new PaymentScheduleRecordMinimumRangeRule(1.6, 140.7);
        PaymentScheduleRecord item = PaymentScheduleRecords.newPaymentScheduleRecord("x", "y");
        item.setMinimum(142.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
