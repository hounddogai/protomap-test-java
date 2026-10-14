package com.acme.finance.cashmgmt.liquidity.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityGroupTest {
    @Test
    void startsInProposed() {
        LiquidityGroup item = LiquidityGroups.newLiquidityGroup("code-517", "title-792");
        assertEquals(LiquidityGroupStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        LiquidityGroup item = LiquidityGroups.newLiquidityGroup("code-517", "title-792");
        try {
            item.moveTo(LiquidityGroupStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityGroupStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LiquidityGroup item = LiquidityGroups.newLiquidityGroup("code-517", "title-792");
        item.setStatus(LiquidityGroupStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityGroupStatus.PROPOSED), "move");
    }
}
