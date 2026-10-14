package com.acme.finance.revrec.contract.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractAssignmentTest {
    @Test
    void startsInNew() {
        ContractAssignment item = ContractAssignments.newContractAssignment("code-595", "label-683");
        assertEquals(ContractAssignmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ContractAssignment item = ContractAssignments.newContractAssignment("code-595", "label-683");
        try {
            item.moveTo(ContractAssignmentStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractAssignmentStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ContractAssignment item = ContractAssignments.newContractAssignment("code-595", "label-683");
        item.setStatus(ContractAssignmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractAssignmentStatus.NEW), "move");
    }
}
