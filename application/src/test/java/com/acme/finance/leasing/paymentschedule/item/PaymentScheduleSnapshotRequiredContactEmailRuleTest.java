package com.acme.finance.leasing.paymentschedule.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleSnapshotRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        PaymentScheduleSnapshotRequiredContactEmailRule rule = new PaymentScheduleSnapshotRequiredContactEmailRule("payment schedule snapshot needs a value");
        PaymentScheduleSnapshot item = PaymentScheduleSnapshots.newPaymentScheduleSnapshot("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
