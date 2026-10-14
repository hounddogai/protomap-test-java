package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleMilestoneTest {
    @Test
    void startsInOpen() {
        PaymentScheduleMilestone item = PaymentScheduleMilestones.newPaymentScheduleMilestone("code-886", "label-798");
        assertEquals(PaymentScheduleMilestoneStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PaymentScheduleMilestone item = PaymentScheduleMilestones.newPaymentScheduleMilestone("code-886", "label-798");
        try {
            item.moveTo(PaymentScheduleMilestoneStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleMilestoneStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PaymentScheduleMilestone item = PaymentScheduleMilestones.newPaymentScheduleMilestone("code-886", "label-798");
        item.setStatus(PaymentScheduleMilestoneStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleMilestoneStatus.OPEN), "move");
    }
}
