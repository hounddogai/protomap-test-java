package com.acme.finance.spendctl.purchasecard.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardAssignmentTest {
    @Test
    void startsInCreated() {
        PurchaseCardAssignment item = PurchaseCardAssignments.newPurchaseCardAssignment("code-523", "title-727");
        assertEquals(PurchaseCardAssignmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        PurchaseCardAssignment item = PurchaseCardAssignments.newPurchaseCardAssignment("code-523", "title-727");
        try {
            item.moveTo(PurchaseCardAssignmentStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardAssignmentStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PurchaseCardAssignment item = PurchaseCardAssignments.newPurchaseCardAssignment("code-523", "title-727");
        item.setStatus(PurchaseCardAssignmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardAssignmentStatus.CREATED), "move");
    }
}
