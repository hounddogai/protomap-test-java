package com.acme.finance.credit.collateral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralAssignmentTest {
    @Test
    void startsInRequested() {
        CollateralAssignment item = CollateralAssignments.newCollateralAssignment("code-736", "label-192");
        assertEquals(CollateralAssignmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CollateralAssignment item = CollateralAssignments.newCollateralAssignment("code-736", "label-192");
        try {
            item.moveTo(CollateralAssignmentStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralAssignmentStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CollateralAssignment item = CollateralAssignments.newCollateralAssignment("code-736", "label-192");
        item.setStatus(CollateralAssignmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralAssignmentStatus.REQUESTED), "move");
    }
}
