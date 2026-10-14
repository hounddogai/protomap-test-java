package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveContractReservationTest {
    @Test
    void startsInCreated() {
        AdaptiveContractReservation item = AdaptiveContractReservations.newAdaptiveContractReservation("code-779", "label-944");
        assertEquals(AdaptiveContractReservationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        AdaptiveContractReservation item = AdaptiveContractReservations.newAdaptiveContractReservation("code-779", "label-944");
        try {
            item.moveTo(AdaptiveContractReservationStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveContractReservationStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AdaptiveContractReservation item = AdaptiveContractReservations.newAdaptiveContractReservation("code-779", "label-944");
        item.setStatus(AdaptiveContractReservationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveContractReservationStatus.CREATED), "move");
    }
}
