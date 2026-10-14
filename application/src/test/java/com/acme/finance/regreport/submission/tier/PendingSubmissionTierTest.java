package com.acme.finance.regreport.submission.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingSubmissionTierTest {
    @Test
    void startsInIdle() {
        PendingSubmissionTier item = PendingSubmissionTiers.newPendingSubmissionTier("code-893", "title-432");
        assertEquals(PendingSubmissionTierStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PendingSubmissionTier item = PendingSubmissionTiers.newPendingSubmissionTier("code-893", "title-432");
        try {
            item.moveTo(PendingSubmissionTierStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingSubmissionTierStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PendingSubmissionTier item = PendingSubmissionTiers.newPendingSubmissionTier("code-893", "title-432");
        item.setStatus(PendingSubmissionTierStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingSubmissionTierStatus.IDLE), "move");
    }
}
