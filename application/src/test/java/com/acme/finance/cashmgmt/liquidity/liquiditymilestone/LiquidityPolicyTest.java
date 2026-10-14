package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityPolicyTest {
    @Test
    void startsInPlanned() {
        LiquidityPolicy item = LiquidityPolicies.newLiquidityPolicy("code-168", "name-723");
        assertEquals(LiquidityPolicyStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        LiquidityPolicy item = LiquidityPolicies.newLiquidityPolicy("code-168", "name-723");
        try {
            item.moveTo(LiquidityPolicyStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityPolicyStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LiquidityPolicy item = LiquidityPolicies.newLiquidityPolicy("code-168", "name-723");
        item.setStatus(LiquidityPolicyStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityPolicyStatus.PLANNED), "move");
    }
}
