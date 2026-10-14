package com.acme.finance.closeops.journal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalReservationTest {
    @Test
    void startsInProposed() {
        JournalReservation item = JournalReservations.newJournalReservation("code-396", "title-899");
        assertEquals(JournalReservationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        JournalReservation item = JournalReservations.newJournalReservation("code-396", "title-899");
        try {
            item.moveTo(JournalReservationStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalReservationStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        JournalReservation item = JournalReservations.newJournalReservation("code-396", "title-899");
        item.setStatus(JournalReservationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalReservationStatus.PROPOSED), "move");
    }
}
