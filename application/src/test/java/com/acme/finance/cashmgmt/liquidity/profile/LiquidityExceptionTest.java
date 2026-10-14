package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityExceptionTest {
    @Test
    void startsInNew() {
        LiquidityException item = LiquidityExceptions.newLiquidityException("code-60", "name-873");
        assertEquals(LiquidityExceptionStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        LiquidityException item = LiquidityExceptions.newLiquidityException("code-60", "name-873");
        try {
            item.moveTo(LiquidityExceptionStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityExceptionStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LiquidityException item = LiquidityExceptions.newLiquidityException("code-60", "name-873");
        item.setStatus(LiquidityExceptionStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityExceptionStatus.NEW), "move");
    }
}
