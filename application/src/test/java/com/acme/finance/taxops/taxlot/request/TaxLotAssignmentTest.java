package com.acme.finance.taxops.taxlot.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotAssignmentTest {
    @Test
    void startsInProposed() {
        TaxLotAssignment item = TaxLotAssignments.newTaxLotAssignment("code-150", "name-75");
        assertEquals(TaxLotAssignmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        TaxLotAssignment item = TaxLotAssignments.newTaxLotAssignment("code-150", "name-75");
        try {
            item.moveTo(TaxLotAssignmentStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotAssignmentStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TaxLotAssignment item = TaxLotAssignments.newTaxLotAssignment("code-150", "name-75");
        item.setStatus(TaxLotAssignmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotAssignmentStatus.PROPOSED), "move");
    }
}
