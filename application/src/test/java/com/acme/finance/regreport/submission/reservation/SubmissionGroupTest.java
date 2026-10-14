package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionGroupTest {
    @Test
    void startsInCreated() {
        SubmissionGroup item = SubmissionGroups.newSubmissionGroup("code-12", "name-908");
        assertEquals(SubmissionGroupStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        SubmissionGroup item = SubmissionGroups.newSubmissionGroup("code-12", "name-908");
        try {
            item.moveTo(SubmissionGroupStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionGroupStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        SubmissionGroup item = SubmissionGroups.newSubmissionGroup("code-12", "name-908");
        item.setStatus(SubmissionGroupStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionGroupStatus.CREATED), "move");
    }
}
