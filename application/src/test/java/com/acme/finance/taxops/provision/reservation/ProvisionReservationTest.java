package com.acme.finance.taxops.provision.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionReservationTest {
    @Test
    void startsInRequested() {
        ProvisionReservation item = ProvisionReservations.newProvisionReservation("code-858", "label-289");
        assertEquals(ProvisionReservationStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ProvisionReservation item = ProvisionReservations.newProvisionReservation("code-858", "label-289");
        try {
            item.moveTo(ProvisionReservationStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionReservationStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ProvisionReservation item = ProvisionReservations.newProvisionReservation("code-858", "label-289");
        item.setStatus(ProvisionReservationStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionReservationStatus.REQUESTED), "move");
    }
}
