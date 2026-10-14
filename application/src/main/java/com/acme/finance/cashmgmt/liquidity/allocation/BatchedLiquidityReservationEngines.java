package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedLiquidityReservationEngines {
    private BatchedLiquidityReservationEngines() {}

    public static BatchedLiquidityReservationEngine defaultBatchedLiquidityReservationEngine(Registry flags) {
        return new BatchedLiquidityReservationEngine(
                new ArrayList<>(List.of(
                        new PercentBatchedLiquidityReservationAdjuster(10.6),
                        new BatchedLiquidityReservationApprovalLimitOffsetAdjuster(1.7),
                        new TieredBatchedLiquidityReservationAdjuster(
                                new ArrayList<>(List.of(1310.0, 2479.0, 8096.0, 9245.0)),
                                new ArrayList<>(List.of(0.82, 1.14, 0.84, 1.08))),
                        new RoundingBatchedLiquidityReservationAdjuster(5.0),
                        new FlaggedBatchedLiquidityReservationAdjuster(flags, "batched-liquidity-reservation-manual", -3.1))),
                new ArrayList<>(),
                2.6,
                2007.8);
    }
}
