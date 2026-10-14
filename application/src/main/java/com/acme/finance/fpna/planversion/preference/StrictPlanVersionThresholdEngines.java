package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictPlanVersionThresholdEngines {
    private StrictPlanVersionThresholdEngines() {}

    public static StrictPlanVersionThresholdEngine defaultStrictPlanVersionThresholdEngine(Registry flags) {
        return new StrictPlanVersionThresholdEngine(
                new ArrayList<>(List.of(
                        new RoundingStrictPlanVersionThresholdAdjuster(0.05),
                        new FlaggedStrictPlanVersionThresholdAdjuster(flags, "strict-plan-version-threshold-scheduled", -3.2),
                        new PercentStrictPlanVersionThresholdAdjuster(-23.7))),
                new ArrayList<>(),
                3.5,
                44643.8);
    }
}
