package com.acme.finance.leasing.paymentschedule.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleRecordDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        ScheduledPaymentScheduleRecordDiscountRangeRule rule = new ScheduledPaymentScheduleRecordDiscountRangeRule(0.6, 1557.6);
        ScheduledPaymentScheduleRecord item = ScheduledPaymentScheduleRecords.newScheduledPaymentScheduleRecord("x", "y");
        item.setDiscount(1559.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
