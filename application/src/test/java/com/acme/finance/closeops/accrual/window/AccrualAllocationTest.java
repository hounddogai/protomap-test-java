package com.acme.finance.closeops.accrual.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualAllocationTest {
    @Test
    void startsInRequested() {
        AccrualAllocation item = AccrualAllocations.newAccrualAllocation("code-64", "label-376");
        assertEquals(AccrualAllocationStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        AccrualAllocation item = AccrualAllocations.newAccrualAllocation("code-64", "label-376");
        try {
            item.moveTo(AccrualAllocationStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualAllocationStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AccrualAllocation item = AccrualAllocations.newAccrualAllocation("code-64", "label-376");
        item.setStatus(AccrualAllocationStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualAllocationStatus.REQUESTED), "move");
    }
}
