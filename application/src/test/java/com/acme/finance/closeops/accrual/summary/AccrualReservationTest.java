package com.acme.finance.closeops.accrual.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualReservationTest {
    @Test
    void startsInCreated() {
        AccrualReservation item = AccrualReservations.newAccrualReservation("code-390", "name-834");
        assertEquals(AccrualReservationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        AccrualReservation item = AccrualReservations.newAccrualReservation("code-390", "name-834");
        try {
            item.moveTo(AccrualReservationStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualReservationStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AccrualReservation item = AccrualReservations.newAccrualReservation("code-390", "name-834");
        item.setStatus(AccrualReservationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualReservationStatus.CREATED), "move");
    }
}
