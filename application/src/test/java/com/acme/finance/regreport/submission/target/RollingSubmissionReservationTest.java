package com.acme.finance.regreport.submission.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingSubmissionReservationTest {
    @Test
    void startsInCreated() {
        RollingSubmissionReservation item = RollingSubmissionReservations.newRollingSubmissionReservation("code-506", "label-504");
        assertEquals(RollingSubmissionReservationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RollingSubmissionReservation item = RollingSubmissionReservations.newRollingSubmissionReservation("code-506", "label-504");
        try {
            item.moveTo(RollingSubmissionReservationStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingSubmissionReservationStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RollingSubmissionReservation item = RollingSubmissionReservations.newRollingSubmissionReservation("code-506", "label-504");
        item.setStatus(RollingSubmissionReservationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingSubmissionReservationStatus.CREATED), "move");
    }
}
