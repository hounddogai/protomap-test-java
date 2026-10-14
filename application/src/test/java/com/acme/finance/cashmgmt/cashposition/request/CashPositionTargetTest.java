package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionTargetTest {
    @Test
    void startsInNew() {
        CashPositionTarget item = CashPositionTargets.newCashPositionTarget("code-156", "name-764");
        assertEquals(CashPositionTargetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        CashPositionTarget item = CashPositionTargets.newCashPositionTarget("code-156", "name-764");
        try {
            item.moveTo(CashPositionTargetStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionTargetStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CashPositionTarget item = CashPositionTargets.newCashPositionTarget("code-156", "name-764");
        item.setStatus(CashPositionTargetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionTargetStatus.NEW), "move");
    }
}
