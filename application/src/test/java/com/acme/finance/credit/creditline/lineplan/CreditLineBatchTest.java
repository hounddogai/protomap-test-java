package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineBatchTest {
    @Test
    void startsInDraft() {
        CreditLineBatch item = CreditLineBatches.newCreditLineBatch("code-955", "title-203");
        assertEquals(CreditLineBatchStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        CreditLineBatch item = CreditLineBatches.newCreditLineBatch("code-955", "title-203");
        try {
            item.moveTo(CreditLineBatchStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineBatchStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CreditLineBatch item = CreditLineBatches.newCreditLineBatch("code-955", "title-203");
        item.setStatus(CreditLineBatchStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineBatchStatus.DRAFT), "move");
    }
}
