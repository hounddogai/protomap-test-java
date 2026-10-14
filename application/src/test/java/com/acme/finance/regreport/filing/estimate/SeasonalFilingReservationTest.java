package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalFilingReservationTest {
    @Test
    void startsInOpen() {
        SeasonalFilingReservation item = SeasonalFilingReservations.newSeasonalFilingReservation("code-620", "label-404");
        assertEquals(SeasonalFilingReservationStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        SeasonalFilingReservation item = SeasonalFilingReservations.newSeasonalFilingReservation("code-620", "label-404");
        try {
            item.moveTo(SeasonalFilingReservationStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalFilingReservationStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SeasonalFilingReservation item = SeasonalFilingReservations.newSeasonalFilingReservation("code-620", "label-404");
        item.setStatus(SeasonalFilingReservationStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalFilingReservationStatus.OPEN), "move");
    }
}
