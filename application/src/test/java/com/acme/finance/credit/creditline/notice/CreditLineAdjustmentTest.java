package com.acme.finance.credit.creditline.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineAdjustmentTest {
    @Test
    void startsInProposed() {
        CreditLineAdjustment item = CreditLineAdjustments.newCreditLineAdjustment("code-324", "title-712");
        assertEquals(CreditLineAdjustmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        CreditLineAdjustment item = CreditLineAdjustments.newCreditLineAdjustment("code-324", "title-712");
        try {
            item.moveTo(CreditLineAdjustmentStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineAdjustmentStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CreditLineAdjustment item = CreditLineAdjustments.newCreditLineAdjustment("code-324", "title-712");
        item.setStatus(CreditLineAdjustmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineAdjustmentStatus.PROPOSED), "move");
    }
}
