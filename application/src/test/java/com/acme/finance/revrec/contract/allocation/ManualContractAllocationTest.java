package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualContractAllocationTest {
    @Test
    void startsInProposed() {
        ManualContractAllocation item = ManualContractAllocations.newManualContractAllocation("code-726", "title-620");
        assertEquals(ManualContractAllocationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ManualContractAllocation item = ManualContractAllocations.newManualContractAllocation("code-726", "title-620");
        try {
            item.moveTo(ManualContractAllocationStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualContractAllocationStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ManualContractAllocation item = ManualContractAllocations.newManualContractAllocation("code-726", "title-620");
        item.setStatus(ManualContractAllocationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualContractAllocationStatus.PROPOSED), "move");
    }
}
