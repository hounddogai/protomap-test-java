package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleEntryRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        PaymentScheduleEntryRequiredSourceRule rule = new PaymentScheduleEntryRequiredSourceRule("payment schedule entry needs this field");
        PaymentScheduleEntry item = PaymentScheduleEntries.newPaymentScheduleEntry("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
