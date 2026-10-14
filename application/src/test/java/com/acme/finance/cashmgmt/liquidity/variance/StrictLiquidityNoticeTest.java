package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictLiquidityNoticeTest {
    @Test
    void startsInCreated() {
        StrictLiquidityNotice item = StrictLiquidityNotices.newStrictLiquidityNotice("code-950", "name-383");
        assertEquals(StrictLiquidityNoticeStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        StrictLiquidityNotice item = StrictLiquidityNotices.newStrictLiquidityNotice("code-950", "name-383");
        try {
            item.moveTo(StrictLiquidityNoticeStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictLiquidityNoticeStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StrictLiquidityNotice item = StrictLiquidityNotices.newStrictLiquidityNotice("code-950", "name-383");
        item.setStatus(StrictLiquidityNoticeStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictLiquidityNoticeStatus.CREATED), "move");
    }
}
