package com.acme.finance.revrec.performanceobligation.obligationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationLedgerTest {
    @Test
    void startsInPlanned() {
        GlobalPerformanceObligationLedger item = GlobalPerformanceObligationLedgers.newGlobalPerformanceObligationLedger("code-684", "title-121");
        assertEquals(GlobalPerformanceObligationLedgerStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        GlobalPerformanceObligationLedger item = GlobalPerformanceObligationLedgers.newGlobalPerformanceObligationLedger("code-684", "title-121");
        try {
            item.moveTo(GlobalPerformanceObligationLedgerStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalPerformanceObligationLedgerStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        GlobalPerformanceObligationLedger item = GlobalPerformanceObligationLedgers.newGlobalPerformanceObligationLedger("code-684", "title-121");
        item.setStatus(GlobalPerformanceObligationLedgerStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalPerformanceObligationLedgerStatus.PLANNED), "move");
    }
}
