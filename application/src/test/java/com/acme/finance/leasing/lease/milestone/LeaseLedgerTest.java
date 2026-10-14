package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseLedgerTest {
    @Test
    void startsInOpen() {
        LeaseLedger item = LeaseLedgers.newLeaseLedger("code-25", "name-562");
        assertEquals(LeaseLedgerStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        LeaseLedger item = LeaseLedgers.newLeaseLedger("code-25", "name-562");
        try {
            item.moveTo(LeaseLedgerStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseLedgerStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LeaseLedger item = LeaseLedgers.newLeaseLedger("code-25", "name-562");
        item.setStatus(LeaseLedgerStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseLedgerStatus.OPEN), "move");
    }
}
