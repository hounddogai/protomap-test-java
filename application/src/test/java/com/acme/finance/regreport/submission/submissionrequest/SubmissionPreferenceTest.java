package com.acme.finance.regreport.submission.submissionrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionPreferenceTest {
    @Test
    void startsInCreated() {
        SubmissionPreference item = SubmissionPreferences.newSubmissionPreference("code-212", "name-151");
        assertEquals(SubmissionPreferenceStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        SubmissionPreference item = SubmissionPreferences.newSubmissionPreference("code-212", "name-151");
        try {
            item.moveTo(SubmissionPreferenceStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionPreferenceStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        SubmissionPreference item = SubmissionPreferences.newSubmissionPreference("code-212", "name-151");
        item.setStatus(SubmissionPreferenceStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionPreferenceStatus.CREATED), "move");
    }
}
