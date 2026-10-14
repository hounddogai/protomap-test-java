package com.acme.finance.investor.commitment.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentReservationTest {
    @Test
    void startsInRequested() {
        CommitmentReservation item = CommitmentReservations.newCommitmentReservation("code-339", "title-259");
        assertEquals(CommitmentReservationStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        CommitmentReservation item = CommitmentReservations.newCommitmentReservation("code-339", "title-259");
        try {
            item.moveTo(CommitmentReservationStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentReservationStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CommitmentReservation item = CommitmentReservations.newCommitmentReservation("code-339", "title-259");
        item.setStatus(CommitmentReservationStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentReservationStatus.REQUESTED), "move");
    }
}
