package com.acme.finance.revrec.schedule.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveSchedulePlanEngines {
    private AdaptiveSchedulePlanEngines() {}

    public static AdaptiveSchedulePlanEngine defaultAdaptiveSchedulePlanEngine(Registry flags) {
        return new AdaptiveSchedulePlanEngine(
                new ArrayList<>(List.of(
                        new TieredAdaptiveSchedulePlanAdjuster(
                                new ArrayList<>(List.of(1868.0, 5344.0, 6733.0)),
                                new ArrayList<>(List.of(1.08, 1.12, 0.94))),
                        new PercentAdaptiveSchedulePlanAdjuster(-19.7),
                        new FlaggedAdaptiveSchedulePlanAdjuster(flags, "adaptive-schedule-plan-legacy", -1.8))),
                new ArrayList<>(),
                4.6,
                66946.1);
    }
}
