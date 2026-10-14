package com.acme.finance.regreport.submission.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionProfileTest {
    @Test
    void startsInRequested() {
        SubmissionProfile item = SubmissionProfiles.newSubmissionProfile("code-359", "title-156");
        assertEquals(SubmissionProfileStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        SubmissionProfile item = SubmissionProfiles.newSubmissionProfile("code-359", "title-156");
        try {
            item.moveTo(SubmissionProfileStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionProfileStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        SubmissionProfile item = SubmissionProfiles.newSubmissionProfile("code-359", "title-156");
        item.setStatus(SubmissionProfileStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionProfileStatus.REQUESTED), "move");
    }
}
