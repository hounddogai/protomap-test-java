package com.acme.finance.regreport.filing.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingLedgerTest {
    @Test
    void startsInIdle() {
        FilingLedger item = FilingLedgers.newFilingLedger("code-705", "title-858");
        assertEquals(FilingLedgerStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        FilingLedger item = FilingLedgers.newFilingLedger("code-705", "title-858");
        try {
            item.moveTo(FilingLedgerStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingLedgerStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FilingLedger item = FilingLedgers.newFilingLedger("code-705", "title-858");
        item.setStatus(FilingLedgerStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingLedgerStatus.IDLE), "move");
    }
}
