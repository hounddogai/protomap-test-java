package com.acme.finance.cashmgmt.pool.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPoolLedgerTest {
    @Test
    void startsInProposed() {
        FallbackPoolLedger item = FallbackPoolLedgers.newFallbackPoolLedger("code-939", "name-248");
        assertEquals(FallbackPoolLedgerStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FallbackPoolLedger item = FallbackPoolLedgers.newFallbackPoolLedger("code-939", "name-248");
        try {
            item.moveTo(FallbackPoolLedgerStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackPoolLedgerStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FallbackPoolLedger item = FallbackPoolLedgers.newFallbackPoolLedger("code-939", "name-248");
        item.setStatus(FallbackPoolLedgerStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackPoolLedgerStatus.PROPOSED), "move");
    }
}
