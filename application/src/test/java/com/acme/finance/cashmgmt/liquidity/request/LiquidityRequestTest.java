package com.acme.finance.cashmgmt.liquidity.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityRequestTest {
    @Test
    void startsInNew() {
        LiquidityRequest item = LiquidityRequests.newLiquidityRequest("code-763", "label-223");
        assertEquals(LiquidityRequestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        LiquidityRequest item = LiquidityRequests.newLiquidityRequest("code-763", "label-223");
        try {
            item.moveTo(LiquidityRequestStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityRequestStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LiquidityRequest item = LiquidityRequests.newLiquidityRequest("code-763", "label-223");
        item.setStatus(LiquidityRequestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityRequestStatus.NEW), "move");
    }
}
