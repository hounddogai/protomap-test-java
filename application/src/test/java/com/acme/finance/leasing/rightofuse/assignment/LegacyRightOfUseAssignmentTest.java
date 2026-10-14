package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyRightOfUseAssignmentTest {
    @Test
    void startsInDraft() {
        LegacyRightOfUseAssignment item = LegacyRightOfUseAssignments.newLegacyRightOfUseAssignment("code-411", "name-392");
        assertEquals(LegacyRightOfUseAssignmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        LegacyRightOfUseAssignment item = LegacyRightOfUseAssignments.newLegacyRightOfUseAssignment("code-411", "name-392");
        try {
            item.moveTo(LegacyRightOfUseAssignmentStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyRightOfUseAssignmentStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LegacyRightOfUseAssignment item = LegacyRightOfUseAssignments.newLegacyRightOfUseAssignment("code-411", "name-392");
        item.setStatus(LegacyRightOfUseAssignmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyRightOfUseAssignmentStatus.DRAFT), "move");
    }
}
