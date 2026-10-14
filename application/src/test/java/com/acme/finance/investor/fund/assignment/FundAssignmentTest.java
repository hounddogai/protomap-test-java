package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundAssignmentTest {
    @Test
    void startsInProposed() {
        FundAssignment item = FundAssignments.newFundAssignment("code-442", "label-455");
        assertEquals(FundAssignmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FundAssignment item = FundAssignments.newFundAssignment("code-442", "label-455");
        try {
            item.moveTo(FundAssignmentStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundAssignmentStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FundAssignment item = FundAssignments.newFundAssignment("code-442", "label-455");
        item.setStatus(FundAssignmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundAssignmentStatus.PROPOSED), "move");
    }
}
