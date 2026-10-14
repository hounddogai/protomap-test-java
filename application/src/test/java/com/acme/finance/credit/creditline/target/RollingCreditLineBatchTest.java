package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingCreditLineBatchTest {
    @Test
    void startsInDraft() {
        RollingCreditLineBatch item = RollingCreditLineBatches.newRollingCreditLineBatch("code-121", "label-804");
        assertEquals(RollingCreditLineBatchStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        RollingCreditLineBatch item = RollingCreditLineBatches.newRollingCreditLineBatch("code-121", "label-804");
        try {
            item.moveTo(RollingCreditLineBatchStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingCreditLineBatchStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RollingCreditLineBatch item = RollingCreditLineBatches.newRollingCreditLineBatch("code-121", "label-804");
        item.setStatus(RollingCreditLineBatchStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingCreditLineBatchStatus.DRAFT), "move");
    }
}
