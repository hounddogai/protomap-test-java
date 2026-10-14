package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalPlanVersionPreferenceEngines {
    private GlobalPlanVersionPreferenceEngines() {}

    public static GlobalPlanVersionPreferenceEngine defaultGlobalPlanVersionPreferenceEngine(Registry flags) {
        return new GlobalPlanVersionPreferenceEngine(
                new ArrayList<>(List.of(
                        new CapGlobalPlanVersionPreferenceAdjuster(6156.0),
                        new FlaggedGlobalPlanVersionPreferenceAdjuster(flags, "global-plan-version-preference-weighted", 5.7),
                        new RoundingGlobalPlanVersionPreferenceAdjuster(5.0),
                        new GlobalPlanVersionPreferenceBatchSizeOffsetAdjuster(0.05),
                        new PercentGlobalPlanVersionPreferenceAdjuster(17.2))),
                new ArrayList<>(),
                0.5,
                59504.4);
    }
}
