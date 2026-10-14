package com.acme.finance.leasing.paymentschedule.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleSnapshotRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        PaymentScheduleSnapshotRequiredUnitRule rule = new PaymentScheduleSnapshotRequiredUnitRule("payment schedule snapshot needs a value");
        PaymentScheduleSnapshot item = PaymentScheduleSnapshots.newPaymentScheduleSnapshot("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
