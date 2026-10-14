package com.acme.finance.investor.allocation.allocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryAllocationAdjustmentTest {
    @Test
    void startsInCreated() {
        PrimaryAllocationAdjustment item = PrimaryAllocationAdjustments.newPrimaryAllocationAdjustment("code-231", "name-310");
        assertEquals(PrimaryAllocationAdjustmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PrimaryAllocationAdjustment item = PrimaryAllocationAdjustments.newPrimaryAllocationAdjustment("code-231", "name-310");
        try {
            item.moveTo(PrimaryAllocationAdjustmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryAllocationAdjustmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PrimaryAllocationAdjustment item = PrimaryAllocationAdjustments.newPrimaryAllocationAdjustment("code-231", "name-310");
        item.setStatus(PrimaryAllocationAdjustmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryAllocationAdjustmentStatus.CREATED), "move");
    }
}
