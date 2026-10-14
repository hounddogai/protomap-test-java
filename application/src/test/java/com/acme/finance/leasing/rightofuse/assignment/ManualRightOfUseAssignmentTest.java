package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRightOfUseAssignmentTest {
    @Test
    void startsInDraft() {
        ManualRightOfUseAssignment item = ManualRightOfUseAssignments.newManualRightOfUseAssignment("code-85", "title-68");
        assertEquals(ManualRightOfUseAssignmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        ManualRightOfUseAssignment item = ManualRightOfUseAssignments.newManualRightOfUseAssignment("code-85", "title-68");
        try {
            item.moveTo(ManualRightOfUseAssignmentStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualRightOfUseAssignmentStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ManualRightOfUseAssignment item = ManualRightOfUseAssignments.newManualRightOfUseAssignment("code-85", "title-68");
        item.setStatus(ManualRightOfUseAssignmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualRightOfUseAssignmentStatus.DRAFT), "move");
    }
}
