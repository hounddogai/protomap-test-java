package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachLedgerTest {
    @Test
    void startsInPlanned() {
        LimitBreachLedger item = LimitBreachLedgers.newLimitBreachLedger("code-640", "label-563");
        assertEquals(LimitBreachLedgerStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        LimitBreachLedger item = LimitBreachLedgers.newLimitBreachLedger("code-640", "label-563");
        try {
            item.moveTo(LimitBreachLedgerStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachLedgerStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LimitBreachLedger item = LimitBreachLedgers.newLimitBreachLedger("code-640", "label-563");
        item.setStatus(LimitBreachLedgerStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachLedgerStatus.PLANNED), "move");
    }
}
