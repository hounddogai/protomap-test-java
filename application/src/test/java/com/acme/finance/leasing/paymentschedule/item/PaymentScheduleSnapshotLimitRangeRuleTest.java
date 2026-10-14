package com.acme.finance.leasing.paymentschedule.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleSnapshotLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        PaymentScheduleSnapshotLimitRangeRule rule = new PaymentScheduleSnapshotLimitRangeRule(32, 80);
        PaymentScheduleSnapshot item = PaymentScheduleSnapshots.newPaymentScheduleSnapshot("x", "y");
        item.setLimit(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
