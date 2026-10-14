package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantLedgerTest {
    @Test
    void startsInIdle() {
        CovenantLedger item = CovenantLedgers.newCovenantLedger("code-198", "name-915");
        assertEquals(CovenantLedgerStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        CovenantLedger item = CovenantLedgers.newCovenantLedger("code-198", "name-915");
        try {
            item.moveTo(CovenantLedgerStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantLedgerStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CovenantLedger item = CovenantLedgers.newCovenantLedger("code-198", "name-915");
        item.setStatus(CovenantLedgerStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantLedgerStatus.IDLE), "move");
    }
}
