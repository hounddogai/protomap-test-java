package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionReservationTest {
    @Test
    void startsInProposed() {
        SubmissionReservation item = SubmissionReservations.newSubmissionReservation("code-114", "name-594");
        assertEquals(SubmissionReservationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        SubmissionReservation item = SubmissionReservations.newSubmissionReservation("code-114", "name-594");
        try {
            item.moveTo(SubmissionReservationStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionReservationStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        SubmissionReservation item = SubmissionReservations.newSubmissionReservation("code-114", "name-594");
        item.setStatus(SubmissionReservationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionReservationStatus.PROPOSED), "move");
    }
}
