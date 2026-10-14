package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalBankStatementReservationTest {
    @Test
    void startsInIdle() {
        SeasonalBankStatementReservation item = SeasonalBankStatementReservations.newSeasonalBankStatementReservation("code-74", "title-72");
        assertEquals(SeasonalBankStatementReservationStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        SeasonalBankStatementReservation item = SeasonalBankStatementReservations.newSeasonalBankStatementReservation("code-74", "title-72");
        try {
            item.moveTo(SeasonalBankStatementReservationStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalBankStatementReservationStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SeasonalBankStatementReservation item = SeasonalBankStatementReservations.newSeasonalBankStatementReservation("code-74", "title-72");
        item.setStatus(SeasonalBankStatementReservationStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalBankStatementReservationStatus.IDLE), "move");
    }
}
