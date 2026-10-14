package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionSnapshotTest {
    @Test
    void startsInPlanned() {
        SubmissionSnapshot item = SubmissionSnapshots.newSubmissionSnapshot("code-473", "name-521");
        assertEquals(SubmissionSnapshotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        SubmissionSnapshot item = SubmissionSnapshots.newSubmissionSnapshot("code-473", "name-521");
        try {
            item.moveTo(SubmissionSnapshotStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionSnapshotStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SubmissionSnapshot item = SubmissionSnapshots.newSubmissionSnapshot("code-473", "name-521");
        item.setStatus(SubmissionSnapshotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionSnapshotStatus.PLANNED), "move");
    }
}
