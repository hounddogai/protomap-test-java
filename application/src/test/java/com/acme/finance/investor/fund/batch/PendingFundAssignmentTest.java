package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingFundAssignmentTest {
    @Test
    void startsInNew() {
        PendingFundAssignment item = PendingFundAssignments.newPendingFundAssignment("code-16", "label-391");
        assertEquals(PendingFundAssignmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        PendingFundAssignment item = PendingFundAssignments.newPendingFundAssignment("code-16", "label-391");
        try {
            item.moveTo(PendingFundAssignmentStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingFundAssignmentStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PendingFundAssignment item = PendingFundAssignments.newPendingFundAssignment("code-16", "label-391");
        item.setStatus(PendingFundAssignmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingFundAssignmentStatus.NEW), "move");
    }
}
