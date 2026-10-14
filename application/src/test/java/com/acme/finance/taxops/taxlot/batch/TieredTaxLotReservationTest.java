package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredTaxLotReservationTest {
    @Test
    void startsInOpen() {
        TieredTaxLotReservation item = TieredTaxLotReservations.newTieredTaxLotReservation("code-617", "title-475");
        assertEquals(TieredTaxLotReservationStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        TieredTaxLotReservation item = TieredTaxLotReservations.newTieredTaxLotReservation("code-617", "title-475");
        try {
            item.moveTo(TieredTaxLotReservationStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredTaxLotReservationStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        TieredTaxLotReservation item = TieredTaxLotReservations.newTieredTaxLotReservation("code-617", "title-475");
        item.setStatus(TieredTaxLotReservationStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredTaxLotReservationStatus.OPEN), "move");
    }
}
