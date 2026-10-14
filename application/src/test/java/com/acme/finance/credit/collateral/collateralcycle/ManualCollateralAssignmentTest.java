package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCollateralAssignmentTest {
    @Test
    void startsInCreated() {
        ManualCollateralAssignment item = ManualCollateralAssignments.newManualCollateralAssignment("code-501", "title-1");
        assertEquals(ManualCollateralAssignmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ManualCollateralAssignment item = ManualCollateralAssignments.newManualCollateralAssignment("code-501", "title-1");
        try {
            item.moveTo(ManualCollateralAssignmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualCollateralAssignmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ManualCollateralAssignment item = ManualCollateralAssignments.newManualCollateralAssignment("code-501", "title-1");
        item.setStatus(ManualCollateralAssignmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualCollateralAssignmentStatus.CREATED), "move");
    }
}
