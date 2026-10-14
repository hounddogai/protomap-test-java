package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveSchedulePolicyEngines {
    private AdaptiveSchedulePolicyEngines() {}

    public static AdaptiveSchedulePolicyEngine defaultAdaptiveSchedulePolicyEngine() {
        return new AdaptiveSchedulePolicyEngine(
                new ArrayList<>(List.of(
                        new CapAdaptiveSchedulePolicyAdjuster(35109.0),
                        new LabelAdaptiveSchedulePolicyAdjuster(new HashMap<>(Map.of("central", 1.23, "south", 0.73))),
                        new AdaptiveSchedulePolicyMinimumOffsetAdjuster(1.19),
                        new TieredAdaptiveSchedulePolicyAdjuster(
                                new ArrayList<>(List.of(107.0, 1891.0, 6656.0, 8750.0)),
                                new ArrayList<>(List.of(1.04, 1.01, 1.13, 1.07))),
                        new RoundingAdaptiveSchedulePolicyAdjuster(0.25))),
                new ArrayList<>(),
                3.6,
                63969.1);
    }
}
