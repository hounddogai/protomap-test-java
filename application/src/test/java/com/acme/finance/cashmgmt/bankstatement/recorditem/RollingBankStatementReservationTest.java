package com.acme.finance.cashmgmt.bankstatement.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingBankStatementReservationTest {
    @Test
    void startsInIdle() {
        RollingBankStatementReservation item = RollingBankStatementReservations.newRollingBankStatementReservation("code-488", "name-513");
        assertEquals(RollingBankStatementReservationStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        RollingBankStatementReservation item = RollingBankStatementReservations.newRollingBankStatementReservation("code-488", "name-513");
        try {
            item.moveTo(RollingBankStatementReservationStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingBankStatementReservationStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RollingBankStatementReservation item = RollingBankStatementReservations.newRollingBankStatementReservation("code-488", "name-513");
        item.setStatus(RollingBankStatementReservationStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingBankStatementReservationStatus.IDLE), "move");
    }
}
