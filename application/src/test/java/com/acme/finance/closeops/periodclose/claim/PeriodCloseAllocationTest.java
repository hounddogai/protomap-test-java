package com.acme.finance.closeops.periodclose.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseAllocationTest {
    @Test
    void startsInNew() {
        PeriodCloseAllocation item = PeriodCloseAllocations.newPeriodCloseAllocation("code-887", "label-382");
        assertEquals(PeriodCloseAllocationStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        PeriodCloseAllocation item = PeriodCloseAllocations.newPeriodCloseAllocation("code-887", "label-382");
        try {
            item.moveTo(PeriodCloseAllocationStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseAllocationStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PeriodCloseAllocation item = PeriodCloseAllocations.newPeriodCloseAllocation("code-887", "label-382");
        item.setStatus(PeriodCloseAllocationStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseAllocationStatus.NEW), "move");
    }
}
