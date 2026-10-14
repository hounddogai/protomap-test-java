package com.acme.finance.regreport.submission.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionTierTest {
    @Test
    void startsInOpen() {
        SubmissionTier item = SubmissionTiers.newSubmissionTier("code-231", "title-583");
        assertEquals(SubmissionTierStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        SubmissionTier item = SubmissionTiers.newSubmissionTier("code-231", "title-583");
        try {
            item.moveTo(SubmissionTierStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionTierStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SubmissionTier item = SubmissionTiers.newSubmissionTier("code-231", "title-583");
        item.setStatus(SubmissionTierStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionTierStatus.OPEN), "move");
    }
}
