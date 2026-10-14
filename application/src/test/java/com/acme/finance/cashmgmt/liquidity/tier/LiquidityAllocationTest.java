package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityAllocationTest {
    @Test
    void startsInPlanned() {
        LiquidityAllocation item = LiquidityAllocations.newLiquidityAllocation("code-955", "name-822");
        assertEquals(LiquidityAllocationStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        LiquidityAllocation item = LiquidityAllocations.newLiquidityAllocation("code-955", "name-822");
        try {
            item.moveTo(LiquidityAllocationStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityAllocationStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LiquidityAllocation item = LiquidityAllocations.newLiquidityAllocation("code-955", "name-822");
        item.setStatus(LiquidityAllocationStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityAllocationStatus.PLANNED), "move");
    }
}
