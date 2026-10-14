package com.acme.finance.revrec.contract.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractReservationTest {
    @Test
    void startsInNew() {
        ContractReservation item = ContractReservations.newContractReservation("code-526", "title-871");
        assertEquals(ContractReservationStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ContractReservation item = ContractReservations.newContractReservation("code-526", "title-871");
        try {
            item.moveTo(ContractReservationStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractReservationStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ContractReservation item = ContractReservations.newContractReservation("code-526", "title-871");
        item.setStatus(ContractReservationStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractReservationStatus.NEW), "move");
    }
}
