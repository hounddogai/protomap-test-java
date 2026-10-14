package com.acme.finance.revrec.contract.contractbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedContractBundleTest {
    @Test
    void startsInIdle() {
        BatchedContractBundle item = BatchedContractBundles.newBatchedContractBundle("code-770", "name-738");
        assertEquals(BatchedContractBundleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        BatchedContractBundle item = BatchedContractBundles.newBatchedContractBundle("code-770", "name-738");
        try {
            item.moveTo(BatchedContractBundleStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedContractBundleStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BatchedContractBundle item = BatchedContractBundles.newBatchedContractBundle("code-770", "name-738");
        item.setStatus(BatchedContractBundleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedContractBundleStatus.IDLE), "move");
    }
}
