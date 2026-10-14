package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleCheckpointRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        PaymentScheduleCheckpointRequiredContactEmailRule rule = new PaymentScheduleCheckpointRequiredContactEmailRule("payment schedule checkpoint needs an entry");
        PaymentScheduleCheckpoint item = PaymentScheduleCheckpoints.newPaymentScheduleCheckpoint("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
