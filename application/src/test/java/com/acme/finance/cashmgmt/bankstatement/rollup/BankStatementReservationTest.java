package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementReservationTest {
    @Test
    void startsInDraft() {
        BankStatementReservation item = BankStatementReservations.newBankStatementReservation("code-106", "title-575");
        assertEquals(BankStatementReservationStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        BankStatementReservation item = BankStatementReservations.newBankStatementReservation("code-106", "title-575");
        try {
            item.moveTo(BankStatementReservationStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementReservationStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BankStatementReservation item = BankStatementReservations.newBankStatementReservation("code-106", "title-575");
        item.setStatus(BankStatementReservationStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementReservationStatus.DRAFT), "move");
    }
}
