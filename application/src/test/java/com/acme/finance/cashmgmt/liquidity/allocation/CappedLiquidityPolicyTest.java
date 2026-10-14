package com.acme.finance.cashmgmt.liquidity.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedLiquidityPolicyTest {
    @Test
    void startsInNew() {
        CappedLiquidityPolicy item = CappedLiquidityPolicies.newCappedLiquidityPolicy("code-42", "label-686");
        assertEquals(CappedLiquidityPolicyStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        CappedLiquidityPolicy item = CappedLiquidityPolicies.newCappedLiquidityPolicy("code-42", "label-686");
        try {
            item.moveTo(CappedLiquidityPolicyStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedLiquidityPolicyStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CappedLiquidityPolicy item = CappedLiquidityPolicies.newCappedLiquidityPolicy("code-42", "label-686");
        item.setStatus(CappedLiquidityPolicyStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedLiquidityPolicyStatus.NEW), "move");
    }
}
