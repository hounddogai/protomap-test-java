package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingAllocationTest {
    @Test
    void startsInNew() {
        FilingAllocation item = FilingAllocations.newFilingAllocation("code-42", "title-159");
        assertEquals(FilingAllocationStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        FilingAllocation item = FilingAllocations.newFilingAllocation("code-42", "title-159");
        try {
            item.moveTo(FilingAllocationStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingAllocationStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FilingAllocation item = FilingAllocations.newFilingAllocation("code-42", "title-159");
        item.setStatus(FilingAllocationStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingAllocationStatus.NEW), "move");
    }
}
