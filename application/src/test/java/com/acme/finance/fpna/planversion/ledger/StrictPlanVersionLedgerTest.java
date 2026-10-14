package com.acme.finance.fpna.planversion.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPlanVersionLedgerTest {
    @Test
    void startsInIdle() {
        StrictPlanVersionLedger item = StrictPlanVersionLedgers.newStrictPlanVersionLedger("code-939", "title-230");
        assertEquals(StrictPlanVersionLedgerStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        StrictPlanVersionLedger item = StrictPlanVersionLedgers.newStrictPlanVersionLedger("code-939", "title-230");
        try {
            item.moveTo(StrictPlanVersionLedgerStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictPlanVersionLedgerStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        StrictPlanVersionLedger item = StrictPlanVersionLedgers.newStrictPlanVersionLedger("code-939", "title-230");
        item.setStatus(StrictPlanVersionLedgerStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictPlanVersionLedgerStatus.IDLE), "move");
    }
}
