package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedPlanVersionSlotEngines {
    private BatchedPlanVersionSlotEngines() {}

    public static BatchedPlanVersionSlotEngine defaultBatchedPlanVersionSlotEngine(Registry flags) {
        return new BatchedPlanVersionSlotEngine(
                new ArrayList<>(List.of(
                        new CapBatchedPlanVersionSlotAdjuster(24798.0),
                        new FlaggedBatchedPlanVersionSlotAdjuster(flags, "batched-plan-version-slot-pending", -5.6),
                        new RoundingBatchedPlanVersionSlotAdjuster(5.0),
                        new TieredBatchedPlanVersionSlotAdjuster(
                                new ArrayList<>(List.of(5800.0, 9120.0)),
                                new ArrayList<>(List.of(0.87, 0.99))),
                        new NameBatchedPlanVersionSlotAdjuster(
                                new HashMap<>(Map.of("north", 1.24, "east", 1.21, "central", 1.32))))),
                new ArrayList<>(),
                2.1,
                10794.6);
    }
}
