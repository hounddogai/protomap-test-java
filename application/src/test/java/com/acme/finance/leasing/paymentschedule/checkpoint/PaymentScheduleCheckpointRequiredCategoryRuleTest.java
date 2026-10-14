package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleCheckpointRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        PaymentScheduleCheckpointRequiredCategoryRule rule = new PaymentScheduleCheckpointRequiredCategoryRule("payment schedule checkpoint needs a value");
        PaymentScheduleCheckpoint item = PaymentScheduleCheckpoints.newPaymentScheduleCheckpoint("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
