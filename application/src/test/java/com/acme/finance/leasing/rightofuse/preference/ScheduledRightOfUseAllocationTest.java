package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledRightOfUseAllocationTest {
    @Test
    void startsInPlanned() {
        ScheduledRightOfUseAllocation item = ScheduledRightOfUseAllocations.newScheduledRightOfUseAllocation("code-870", "title-105");
        assertEquals(ScheduledRightOfUseAllocationStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ScheduledRightOfUseAllocation item = ScheduledRightOfUseAllocations.newScheduledRightOfUseAllocation("code-870", "title-105");
        try {
            item.moveTo(ScheduledRightOfUseAllocationStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledRightOfUseAllocationStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScheduledRightOfUseAllocation item = ScheduledRightOfUseAllocations.newScheduledRightOfUseAllocation("code-870", "title-105");
        item.setStatus(ScheduledRightOfUseAllocationStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledRightOfUseAllocationStatus.PLANNED), "move");
    }
}
