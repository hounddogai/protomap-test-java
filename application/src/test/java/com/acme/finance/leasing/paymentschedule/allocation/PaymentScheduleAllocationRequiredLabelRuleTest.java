package com.acme.finance.leasing.paymentschedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleAllocationRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PaymentScheduleAllocationRequiredLabelRule rule = new PaymentScheduleAllocationRequiredLabelRule("payment schedule allocation needs this field");
        PaymentScheduleAllocation item = PaymentScheduleAllocations.newPaymentScheduleAllocation("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
