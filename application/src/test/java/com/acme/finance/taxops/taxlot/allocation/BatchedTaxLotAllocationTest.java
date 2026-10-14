package com.acme.finance.taxops.taxlot.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedTaxLotAllocationTest {
    @Test
    void startsInCreated() {
        BatchedTaxLotAllocation item = BatchedTaxLotAllocations.newBatchedTaxLotAllocation("code-7", "name-696");
        assertEquals(BatchedTaxLotAllocationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        BatchedTaxLotAllocation item = BatchedTaxLotAllocations.newBatchedTaxLotAllocation("code-7", "name-696");
        try {
            item.moveTo(BatchedTaxLotAllocationStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedTaxLotAllocationStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BatchedTaxLotAllocation item = BatchedTaxLotAllocations.newBatchedTaxLotAllocation("code-7", "name-696");
        item.setStatus(BatchedTaxLotAllocationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedTaxLotAllocationStatus.CREATED), "move");
    }
}
