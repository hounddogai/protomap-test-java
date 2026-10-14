package com.acme.finance.leasing.paymentschedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleAllocationTest {
    @Test
    void startsInRequested() {
        PaymentScheduleAllocation item = PaymentScheduleAllocations.newPaymentScheduleAllocation("code-21", "label-388");
        assertEquals(PaymentScheduleAllocationStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        PaymentScheduleAllocation item = PaymentScheduleAllocations.newPaymentScheduleAllocation("code-21", "label-388");
        try {
            item.moveTo(PaymentScheduleAllocationStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleAllocationStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PaymentScheduleAllocation item = PaymentScheduleAllocations.newPaymentScheduleAllocation("code-21", "label-388");
        item.setStatus(PaymentScheduleAllocationStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleAllocationStatus.REQUESTED), "move");
    }
}
