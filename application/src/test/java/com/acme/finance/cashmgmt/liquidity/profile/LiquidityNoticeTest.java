package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityNoticeTest {
    @Test
    void startsInProposed() {
        LiquidityNotice item = LiquidityNotices.newLiquidityNotice("code-228", "label-153");
        assertEquals(LiquidityNoticeStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        LiquidityNotice item = LiquidityNotices.newLiquidityNotice("code-228", "label-153");
        try {
            item.moveTo(LiquidityNoticeStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityNoticeStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LiquidityNotice item = LiquidityNotices.newLiquidityNotice("code-228", "label-153");
        item.setStatus(LiquidityNoticeStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityNoticeStatus.PROPOSED), "move");
    }
}
