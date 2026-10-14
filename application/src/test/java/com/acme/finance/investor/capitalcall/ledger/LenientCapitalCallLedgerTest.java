package com.acme.finance.investor.capitalcall.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCapitalCallLedgerTest {
    @Test
    void startsInProposed() {
        LenientCapitalCallLedger item = LenientCapitalCallLedgers.newLenientCapitalCallLedger("code-864", "name-198");
        assertEquals(LenientCapitalCallLedgerStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        LenientCapitalCallLedger item = LenientCapitalCallLedgers.newLenientCapitalCallLedger("code-864", "name-198");
        try {
            item.moveTo(LenientCapitalCallLedgerStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientCapitalCallLedgerStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LenientCapitalCallLedger item = LenientCapitalCallLedgers.newLenientCapitalCallLedger("code-864", "name-198");
        item.setStatus(LenientCapitalCallLedgerStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientCapitalCallLedgerStatus.PROPOSED), "move");
    }
}
