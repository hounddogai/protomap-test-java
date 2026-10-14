package com.acme.finance.revrec.billing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingAssignmentTest {
    @Test
    void startsInProposed() {
        BillingAssignment item = BillingAssignments.newBillingAssignment("code-737", "title-670");
        assertEquals(BillingAssignmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        BillingAssignment item = BillingAssignments.newBillingAssignment("code-737", "title-670");
        try {
            item.moveTo(BillingAssignmentStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingAssignmentStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BillingAssignment item = BillingAssignments.newBillingAssignment("code-737", "title-670");
        item.setStatus(BillingAssignmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingAssignmentStatus.PROPOSED), "move");
    }
}
