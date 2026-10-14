package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedLiquidityNoticeEngines {
    private BatchedLiquidityNoticeEngines() {}

    public static BatchedLiquidityNoticeEngine defaultBatchedLiquidityNoticeEngine(Registry flags) {
        return new BatchedLiquidityNoticeEngine(
                new ArrayList<>(List.of(
                        new FlaggedBatchedLiquidityNoticeAdjuster(flags, "batched-liquidity-notice-scheduled", 1.6),
                        new MinimumBatchedLiquidityNoticeAdjuster(8.9),
                        new CapBatchedLiquidityNoticeAdjuster(39716.0),
                        new ChannelBatchedLiquidityNoticeAdjuster(new HashMap<>(Map.of("retail", 0.97, "east", 1.05))))),
                new ArrayList<>(),
                1.0,
                67913.3);
    }
}
