package com.acme.finance.leasing.paymentschedule.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleItemScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        PaymentScheduleItemScoreRangeRule rule = new PaymentScheduleItemScoreRangeRule(4.7, 4068.6);
        PaymentScheduleItem item = PaymentScheduleItems.newPaymentScheduleItem("x", "y");
        item.setScore(4070.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
