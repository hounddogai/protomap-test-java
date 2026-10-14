package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalEliminationLedgerTest {
    @Test
    void startsInDraft() {
        SeasonalEliminationLedger item = SeasonalEliminationLedgers.newSeasonalEliminationLedger("code-452", "name-994");
        assertEquals(SeasonalEliminationLedgerStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        SeasonalEliminationLedger item = SeasonalEliminationLedgers.newSeasonalEliminationLedger("code-452", "name-994");
        try {
            item.moveTo(SeasonalEliminationLedgerStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalEliminationLedgerStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SeasonalEliminationLedger item = SeasonalEliminationLedgers.newSeasonalEliminationLedger("code-452", "name-994");
        item.setStatus(SeasonalEliminationLedgerStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalEliminationLedgerStatus.DRAFT), "move");
    }
}
