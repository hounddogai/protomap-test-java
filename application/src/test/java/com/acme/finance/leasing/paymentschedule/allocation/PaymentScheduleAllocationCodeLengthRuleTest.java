package com.acme.finance.leasing.paymentschedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PaymentScheduleAllocationCodeLengthRule rule = new PaymentScheduleAllocationCodeLengthRule(1000);
        PaymentScheduleAllocation item = PaymentScheduleAllocations.newPaymentScheduleAllocation("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
