package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientContractReservationTest {
    @Test
    void startsInProposed() {
        LenientContractReservation item = LenientContractReservations.newLenientContractReservation("code-982", "name-396");
        assertEquals(LenientContractReservationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        LenientContractReservation item = LenientContractReservations.newLenientContractReservation("code-982", "name-396");
        try {
            item.moveTo(LenientContractReservationStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientContractReservationStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LenientContractReservation item = LenientContractReservations.newLenientContractReservation("code-982", "name-396");
        item.setStatus(LenientContractReservationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientContractReservationStatus.PROPOSED), "move");
    }
}
