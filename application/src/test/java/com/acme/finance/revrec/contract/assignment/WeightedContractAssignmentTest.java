package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedContractAssignmentTest {
    @Test
    void startsInProposed() {
        WeightedContractAssignment item = WeightedContractAssignments.newWeightedContractAssignment("code-773", "label-878");
        assertEquals(WeightedContractAssignmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        WeightedContractAssignment item = WeightedContractAssignments.newWeightedContractAssignment("code-773", "label-878");
        try {
            item.moveTo(WeightedContractAssignmentStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedContractAssignmentStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        WeightedContractAssignment item = WeightedContractAssignments.newWeightedContractAssignment("code-773", "label-878");
        item.setStatus(WeightedContractAssignmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedContractAssignmentStatus.PROPOSED), "move");
    }
}
