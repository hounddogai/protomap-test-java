package com.acme.finance.closeops.accrual.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualLedgerTest {
    @Test
    void startsInIdle() {
        AccrualLedger item = AccrualLedgers.newAccrualLedger("code-552", "title-730");
        assertEquals(AccrualLedgerStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        AccrualLedger item = AccrualLedgers.newAccrualLedger("code-552", "title-730");
        try {
            item.moveTo(AccrualLedgerStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualLedgerStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AccrualLedger item = AccrualLedgers.newAccrualLedger("code-552", "title-730");
        item.setStatus(AccrualLedgerStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualLedgerStatus.IDLE), "move");
    }
}
