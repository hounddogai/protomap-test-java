package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedSpendLimitReservationTest {
    @Test
    void startsInCreated() {
        CappedSpendLimitReservation item = CappedSpendLimitReservations.newCappedSpendLimitReservation("code-288", "title-988");
        assertEquals(CappedSpendLimitReservationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        CappedSpendLimitReservation item = CappedSpendLimitReservations.newCappedSpendLimitReservation("code-288", "title-988");
        try {
            item.moveTo(CappedSpendLimitReservationStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedSpendLimitReservationStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CappedSpendLimitReservation item = CappedSpendLimitReservations.newCappedSpendLimitReservation("code-288", "title-988");
        item.setStatus(CappedSpendLimitReservationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedSpendLimitReservationStatus.CREATED), "move");
    }
}
