package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPeriodCloseAllocationTest {
    @Test
    void startsInDraft() {
        ScheduledPeriodCloseAllocation item = ScheduledPeriodCloseAllocations.newScheduledPeriodCloseAllocation("code-199", "label-719");
        assertEquals(ScheduledPeriodCloseAllocationStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        ScheduledPeriodCloseAllocation item = ScheduledPeriodCloseAllocations.newScheduledPeriodCloseAllocation("code-199", "label-719");
        try {
            item.moveTo(ScheduledPeriodCloseAllocationStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledPeriodCloseAllocationStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ScheduledPeriodCloseAllocation item = ScheduledPeriodCloseAllocations.newScheduledPeriodCloseAllocation("code-199", "label-719");
        item.setStatus(ScheduledPeriodCloseAllocationStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledPeriodCloseAllocationStatus.DRAFT), "move");
    }
}
