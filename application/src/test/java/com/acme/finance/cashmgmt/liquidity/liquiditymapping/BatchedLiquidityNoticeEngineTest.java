package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedLiquidityNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedLiquidityNoticeEngine engine = BatchedLiquidityNoticeEngines.defaultBatchedLiquidityNoticeEngine(Flags.newRegistry());
        BatchedLiquidityNotice item = BatchedLiquidityNotices.newBatchedLiquidityNotice("code-186", "label-451");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
