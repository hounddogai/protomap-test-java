package com.acme.finance.cashmgmt.liquidity.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityMilestoneTest {
    @Test
    void startsInRequested() {
        LiquidityMilestone item = LiquidityMilestones.newLiquidityMilestone("code-487", "title-689");
        assertEquals(LiquidityMilestoneStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        LiquidityMilestone item = LiquidityMilestones.newLiquidityMilestone("code-487", "title-689");
        try {
            item.moveTo(LiquidityMilestoneStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityMilestoneStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LiquidityMilestone item = LiquidityMilestones.newLiquidityMilestone("code-487", "title-689");
        item.setStatus(LiquidityMilestoneStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityMilestoneStatus.REQUESTED), "move");
    }
}
