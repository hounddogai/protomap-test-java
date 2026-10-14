package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualSubmissionRecordTest {
    @Test
    void startsInRequested() {
        ManualSubmissionRecord item = ManualSubmissionRecords.newManualSubmissionRecord("code-370", "name-996");
        assertEquals(ManualSubmissionRecordStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ManualSubmissionRecord item = ManualSubmissionRecords.newManualSubmissionRecord("code-370", "name-996");
        try {
            item.moveTo(ManualSubmissionRecordStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualSubmissionRecordStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ManualSubmissionRecord item = ManualSubmissionRecords.newManualSubmissionRecord("code-370", "name-996");
        item.setStatus(ManualSubmissionRecordStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualSubmissionRecordStatus.REQUESTED), "move");
    }
}
