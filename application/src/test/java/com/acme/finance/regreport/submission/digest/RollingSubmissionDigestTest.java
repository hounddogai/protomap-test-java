package com.acme.finance.regreport.submission.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingSubmissionDigestTest {
    @Test
    void startsInCreated() {
        RollingSubmissionDigest item = RollingSubmissionDigests.newRollingSubmissionDigest("code-207", "name-523");
        assertEquals(RollingSubmissionDigestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RollingSubmissionDigest item = RollingSubmissionDigests.newRollingSubmissionDigest("code-207", "name-523");
        try {
            item.moveTo(RollingSubmissionDigestStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingSubmissionDigestStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RollingSubmissionDigest item = RollingSubmissionDigests.newRollingSubmissionDigest("code-207", "name-523");
        item.setStatus(RollingSubmissionDigestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingSubmissionDigestStatus.CREATED), "move");
    }
}
