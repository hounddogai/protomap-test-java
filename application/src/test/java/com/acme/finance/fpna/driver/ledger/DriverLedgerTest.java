package com.acme.finance.fpna.driver.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverLedgerTest {
    @Test
    void startsInProposed() {
        DriverLedger item = DriverLedgers.newDriverLedger("code-706", "label-526");
        assertEquals(DriverLedgerStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        DriverLedger item = DriverLedgers.newDriverLedger("code-706", "label-526");
        try {
            item.moveTo(DriverLedgerStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverLedgerStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DriverLedger item = DriverLedgers.newDriverLedger("code-706", "label-526");
        item.setStatus(DriverLedgerStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverLedgerStatus.PROPOSED), "move");
    }
}
