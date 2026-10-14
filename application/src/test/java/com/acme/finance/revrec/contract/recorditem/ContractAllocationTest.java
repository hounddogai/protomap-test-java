package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractAllocationTest {
    @Test
    void startsInProposed() {
        ContractAllocation item = ContractAllocations.newContractAllocation("code-749", "title-322");
        assertEquals(ContractAllocationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ContractAllocation item = ContractAllocations.newContractAllocation("code-749", "title-322");
        try {
            item.moveTo(ContractAllocationStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractAllocationStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ContractAllocation item = ContractAllocations.newContractAllocation("code-749", "title-322");
        item.setStatus(ContractAllocationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractAllocationStatus.PROPOSED), "move");
    }
}
