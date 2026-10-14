package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingReservationTest {
    @Test
    void startsInProposed() {
        FilingReservation item = FilingReservations.newFilingReservation("code-137", "title-860");
        assertEquals(FilingReservationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FilingReservation item = FilingReservations.newFilingReservation("code-137", "title-860");
        try {
            item.moveTo(FilingReservationStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingReservationStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FilingReservation item = FilingReservations.newFilingReservation("code-137", "title-860");
        item.setStatus(FilingReservationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingReservationStatus.PROPOSED), "move");
    }
}
