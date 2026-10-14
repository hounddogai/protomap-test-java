package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationReservationTest {
    @Test
    void startsInDraft() {
        AttestationReservation item = AttestationReservations.newAttestationReservation("code-590", "title-786");
        assertEquals(AttestationReservationStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        AttestationReservation item = AttestationReservations.newAttestationReservation("code-590", "title-786");
        try {
            item.moveTo(AttestationReservationStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationReservationStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AttestationReservation item = AttestationReservations.newAttestationReservation("code-590", "title-786");
        item.setStatus(AttestationReservationStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationReservationStatus.DRAFT), "move");
    }
}
