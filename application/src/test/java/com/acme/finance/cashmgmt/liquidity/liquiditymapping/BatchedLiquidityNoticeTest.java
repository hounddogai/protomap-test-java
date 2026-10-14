package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedLiquidityNoticeTest {
    @Test
    void startsInProposed() {
        BatchedLiquidityNotice item = BatchedLiquidityNotices.newBatchedLiquidityNotice("code-186", "label-451");
        assertEquals(BatchedLiquidityNoticeStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        BatchedLiquidityNotice item = BatchedLiquidityNotices.newBatchedLiquidityNotice("code-186", "label-451");
        try {
            item.moveTo(BatchedLiquidityNoticeStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedLiquidityNoticeStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BatchedLiquidityNotice item = BatchedLiquidityNotices.newBatchedLiquidityNotice("code-186", "label-451");
        item.setStatus(BatchedLiquidityNoticeStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedLiquidityNoticeStatus.PROPOSED), "move");
    }
}
