package com.acme.finance.fpna.allocation.allocationslot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedAllocationThresholdTest {
    @Test
    void startsInDraft() {
        CappedAllocationThreshold item = CappedAllocationThresholds.newCappedAllocationThreshold("code-196", "name-814");
        assertEquals(CappedAllocationThresholdStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        CappedAllocationThreshold item = CappedAllocationThresholds.newCappedAllocationThreshold("code-196", "name-814");
        try {
            item.moveTo(CappedAllocationThresholdStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedAllocationThresholdStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CappedAllocationThreshold item = CappedAllocationThresholds.newCappedAllocationThreshold("code-196", "name-814");
        item.setStatus(CappedAllocationThresholdStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedAllocationThresholdStatus.DRAFT), "move");
    }
}
