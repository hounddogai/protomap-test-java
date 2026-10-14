package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationScoreTest {
    @Test
    void startsInRequested() {
        AllocationScore item = AllocationScores.newAllocationScore("code-842", "title-22");
        assertEquals(AllocationScoreStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        AllocationScore item = AllocationScores.newAllocationScore("code-842", "title-22");
        try {
            item.moveTo(AllocationScoreStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationScoreStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AllocationScore item = AllocationScores.newAllocationScore("code-842", "title-22");
        item.setStatus(AllocationScoreStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationScoreStatus.REQUESTED), "move");
    }
}
