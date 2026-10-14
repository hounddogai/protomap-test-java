package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultSubmissionRollupTest {
    @Test
    void startsInIdle() {
        DefaultSubmissionRollup item = DefaultSubmissionRollups.newDefaultSubmissionRollup("code-508", "label-752");
        assertEquals(DefaultSubmissionRollupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        DefaultSubmissionRollup item = DefaultSubmissionRollups.newDefaultSubmissionRollup("code-508", "label-752");
        try {
            item.moveTo(DefaultSubmissionRollupStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultSubmissionRollupStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DefaultSubmissionRollup item = DefaultSubmissionRollups.newDefaultSubmissionRollup("code-508", "label-752");
        item.setStatus(DefaultSubmissionRollupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultSubmissionRollupStatus.IDLE), "move");
    }
}
