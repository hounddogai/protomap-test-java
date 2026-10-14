package com.acme.finance.leasing.rightofuse.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseAssignmentTest {
    @Test
    void startsInDraft() {
        RightOfUseAssignment item = RightOfUseAssignments.newRightOfUseAssignment("code-409", "name-393");
        assertEquals(RightOfUseAssignmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        RightOfUseAssignment item = RightOfUseAssignments.newRightOfUseAssignment("code-409", "name-393");
        try {
            item.moveTo(RightOfUseAssignmentStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseAssignmentStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RightOfUseAssignment item = RightOfUseAssignments.newRightOfUseAssignment("code-409", "name-393");
        item.setStatus(RightOfUseAssignmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseAssignmentStatus.DRAFT), "move");
    }
}
