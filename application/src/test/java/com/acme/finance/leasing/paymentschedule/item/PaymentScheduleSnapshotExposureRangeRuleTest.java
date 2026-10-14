package com.acme.finance.leasing.paymentschedule.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleSnapshotExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        PaymentScheduleSnapshotExposureRangeRule rule = new PaymentScheduleSnapshotExposureRangeRule(9.3, 3550.4);
        PaymentScheduleSnapshot item = PaymentScheduleSnapshots.newPaymentScheduleSnapshot("x", "y");
        item.setExposure(3551.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
