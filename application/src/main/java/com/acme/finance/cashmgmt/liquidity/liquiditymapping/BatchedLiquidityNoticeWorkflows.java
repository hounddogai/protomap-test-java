package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedLiquidityNoticeWorkflows {
    private BatchedLiquidityNoticeWorkflows() {}

    public static BatchedLiquidityNoticeCoordinator newBatchedLiquidityNoticeCoordinator(BatchedLiquidityNoticeStore store, Clock clock, Registry flags) {
        return new BatchedLiquidityNoticeCoordinator(
                store,
                BatchedLiquidityNoticeRules.defaultBatchedLiquidityNoticeValidator(),
                clock,
                new ArrayList<>(),
                BatchedLiquidityNoticeEngines.defaultBatchedLiquidityNoticeEngine(flags));
    }
}
