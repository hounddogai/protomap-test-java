package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingReservationTest {
    @Test
    void startsInCreated() {
        FilingReservation item = FilingReservations.newFilingReservation("code-933", "label-57");
        assertEquals(FilingReservationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        FilingReservation item = FilingReservations.newFilingReservation("code-933", "label-57");
        try {
            item.moveTo(FilingReservationStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingReservationStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        FilingReservation item = FilingReservations.newFilingReservation("code-933", "label-57");
        item.setStatus(FilingReservationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingReservationStatus.CREATED), "move");
    }
}
