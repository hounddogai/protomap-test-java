package com.acme.finance.investor.fund.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedFundReservationTest {
    @Test
    void startsInOpen() {
        WeightedFundReservation item = WeightedFundReservations.newWeightedFundReservation("code-176", "title-396");
        assertEquals(WeightedFundReservationStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        WeightedFundReservation item = WeightedFundReservations.newWeightedFundReservation("code-176", "title-396");
        try {
            item.moveTo(WeightedFundReservationStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedFundReservationStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        WeightedFundReservation item = WeightedFundReservations.newWeightedFundReservation("code-176", "title-396");
        item.setStatus(WeightedFundReservationStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedFundReservationStatus.OPEN), "move");
    }
}
