package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionAllocationTest {
    @Test
    void startsInOpen() {
        SubmissionAllocation item = SubmissionAllocations.newSubmissionAllocation("code-407", "title-204");
        assertEquals(SubmissionAllocationStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        SubmissionAllocation item = SubmissionAllocations.newSubmissionAllocation("code-407", "title-204");
        try {
            item.moveTo(SubmissionAllocationStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionAllocationStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SubmissionAllocation item = SubmissionAllocations.newSubmissionAllocation("code-407", "title-204");
        item.setStatus(SubmissionAllocationStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionAllocationStatus.OPEN), "move");
    }
}
