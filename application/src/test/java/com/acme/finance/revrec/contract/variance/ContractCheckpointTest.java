package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractCheckpointTest {
    @Test
    void startsInPlanned() {
        ContractCheckpoint item = ContractCheckpoints.newContractCheckpoint("code-964", "label-194");
        assertEquals(ContractCheckpointStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        ContractCheckpoint item = ContractCheckpoints.newContractCheckpoint("code-964", "label-194");
        try {
            item.moveTo(ContractCheckpointStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractCheckpointStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ContractCheckpoint item = ContractCheckpoints.newContractCheckpoint("code-964", "label-194");
        item.setStatus(ContractCheckpointStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractCheckpointStatus.PLANNED), "move");
    }
}
