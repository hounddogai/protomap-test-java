package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultLiquidityMilestoneTest {
    @Test
    void startsInProposed() {
        DefaultLiquidityMilestone item = DefaultLiquidityMilestones.newDefaultLiquidityMilestone("code-988", "name-415");
        assertEquals(DefaultLiquidityMilestoneStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        DefaultLiquidityMilestone item = DefaultLiquidityMilestones.newDefaultLiquidityMilestone("code-988", "name-415");
        try {
            item.moveTo(DefaultLiquidityMilestoneStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultLiquidityMilestoneStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DefaultLiquidityMilestone item = DefaultLiquidityMilestones.newDefaultLiquidityMilestone("code-988", "name-415");
        item.setStatus(DefaultLiquidityMilestoneStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultLiquidityMilestoneStatus.PROPOSED), "move");
    }
}
