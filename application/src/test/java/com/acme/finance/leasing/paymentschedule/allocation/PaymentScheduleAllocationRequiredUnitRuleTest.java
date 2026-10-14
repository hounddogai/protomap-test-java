package com.acme.finance.leasing.paymentschedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleAllocationRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        PaymentScheduleAllocationRequiredUnitRule rule = new PaymentScheduleAllocationRequiredUnitRule("payment schedule allocation needs an entry");
        PaymentScheduleAllocation item = PaymentScheduleAllocations.newPaymentScheduleAllocation("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
