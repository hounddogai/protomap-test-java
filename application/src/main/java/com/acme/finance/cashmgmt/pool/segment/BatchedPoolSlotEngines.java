package com.acme.finance.cashmgmt.pool.segment;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPoolSlotEngines {
    private BatchedPoolSlotEngines() {}

    public static BatchedPoolSlotEngine defaultBatchedPoolSlotEngine() {
        return new BatchedPoolSlotEngine(
                new ArrayList<>(List.of(
                        new CapBatchedPoolSlotAdjuster(7815.0),
                        new PercentBatchedPoolSlotAdjuster(8.2),
                        new RoundingBatchedPoolSlotAdjuster(5.0))),
                new ArrayList<>(),
                4.7,
                69107.7);
    }
}
