package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TieredPlanVersionThresholdEngines {
    private TieredPlanVersionThresholdEngines() {}

    public static TieredPlanVersionThresholdEngine defaultTieredPlanVersionThresholdEngine(Registry flags) {
        return new TieredPlanVersionThresholdEngine(
                new ArrayList<>(List.of(
                        new TieredTieredPlanVersionThresholdAdjuster(
                                new ArrayList<>(List.of(139.0, 7917.0)),
                                new ArrayList<>(List.of(1.07, 0.97))),
                        new RoundingTieredPlanVersionThresholdAdjuster(0.05),
                        new TieredPlanVersionThresholdBatchSizeOffsetAdjuster(1.1),
                        new PercentTieredPlanVersionThresholdAdjuster(-7.3),
                        new MinimumTieredPlanVersionThresholdAdjuster(37.5),
                        new FlaggedTieredPlanVersionThresholdAdjuster(flags, "tiered-plan-version-threshold-fallback", 8.3))),
                new ArrayList<>(),
                1.5,
                58735.6);
    }
}
