package com.acme.finance.closeops.elimination.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationLedgerTest {
    @Test
    void startsInRequested() {
        EliminationLedger item = EliminationLedgers.newEliminationLedger("code-718", "title-126");
        assertEquals(EliminationLedgerStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        EliminationLedger item = EliminationLedgers.newEliminationLedger("code-718", "title-126");
        try {
            item.moveTo(EliminationLedgerStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationLedgerStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        EliminationLedger item = EliminationLedgers.newEliminationLedger("code-718", "title-126");
        item.setStatus(EliminationLedgerStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationLedgerStatus.REQUESTED), "move");
    }
}
