package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleGroupTest {
    @Test
    void startsInOpen() {
        PaymentScheduleGroup item = PaymentScheduleGroups.newPaymentScheduleGroup("code-758", "label-529");
        assertEquals(PaymentScheduleGroupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        PaymentScheduleGroup item = PaymentScheduleGroups.newPaymentScheduleGroup("code-758", "label-529");
        try {
            item.moveTo(PaymentScheduleGroupStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleGroupStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PaymentScheduleGroup item = PaymentScheduleGroups.newPaymentScheduleGroup("code-758", "label-529");
        item.setStatus(PaymentScheduleGroupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleGroupStatus.OPEN), "move");
    }
}
