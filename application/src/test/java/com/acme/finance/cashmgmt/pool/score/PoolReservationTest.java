package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolReservationTest {
    @Test
    void startsInNew() {
        PoolReservation item = PoolReservations.newPoolReservation("code-752", "name-937");
        assertEquals(PoolReservationStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        PoolReservation item = PoolReservations.newPoolReservation("code-752", "name-937");
        try {
            item.moveTo(PoolReservationStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolReservationStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PoolReservation item = PoolReservations.newPoolReservation("code-752", "name-937");
        item.setStatus(PoolReservationStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolReservationStatus.NEW), "move");
    }
}
