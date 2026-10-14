package com.acme.finance.credit.exposure.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalExposureReservationTest {
    @Test
    void startsInOpen() {
        SeasonalExposureReservation item = SeasonalExposureReservations.newSeasonalExposureReservation("code-210", "title-355");
        assertEquals(SeasonalExposureReservationStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        SeasonalExposureReservation item = SeasonalExposureReservations.newSeasonalExposureReservation("code-210", "title-355");
        try {
            item.moveTo(SeasonalExposureReservationStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalExposureReservationStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SeasonalExposureReservation item = SeasonalExposureReservations.newSeasonalExposureReservation("code-210", "title-355");
        item.setStatus(SeasonalExposureReservationStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalExposureReservationStatus.OPEN), "move");
    }
}
