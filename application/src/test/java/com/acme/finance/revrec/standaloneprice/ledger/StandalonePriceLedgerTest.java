package com.acme.finance.revrec.standaloneprice.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceLedgerTest {
    @Test
    void startsInProposed() {
        StandalonePriceLedger item = StandalonePriceLedgers.newStandalonePriceLedger("code-7", "name-409");
        assertEquals(StandalonePriceLedgerStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        StandalonePriceLedger item = StandalonePriceLedgers.newStandalonePriceLedger("code-7", "name-409");
        try {
            item.moveTo(StandalonePriceLedgerStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceLedgerStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        StandalonePriceLedger item = StandalonePriceLedgers.newStandalonePriceLedger("code-7", "name-409");
        item.setStatus(StandalonePriceLedgerStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceLedgerStatus.PROPOSED), "move");
    }
}
