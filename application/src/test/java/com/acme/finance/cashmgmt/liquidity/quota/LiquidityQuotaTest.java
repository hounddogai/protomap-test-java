package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityQuotaTest {
    @Test
    void startsInIdle() {
        LiquidityQuota item = LiquidityQuotas.newLiquidityQuota("code-99", "label-701");
        assertEquals(LiquidityQuotaStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        LiquidityQuota item = LiquidityQuotas.newLiquidityQuota("code-99", "label-701");
        try {
            item.moveTo(LiquidityQuotaStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityQuotaStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LiquidityQuota item = LiquidityQuotas.newLiquidityQuota("code-99", "label-701");
        item.setStatus(LiquidityQuotaStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityQuotaStatus.IDLE), "move");
    }
}
