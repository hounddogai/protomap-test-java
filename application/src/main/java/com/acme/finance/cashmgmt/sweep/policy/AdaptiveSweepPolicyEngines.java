package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveSweepPolicyEngines {
    private AdaptiveSweepPolicyEngines() {}

    public static AdaptiveSweepPolicyEngine defaultAdaptiveSweepPolicyEngine() {
        return new AdaptiveSweepPolicyEngine(
                new ArrayList<>(List.of(
                        new PercentAdaptiveSweepPolicyAdjuster(10.9),
                        new RoundingAdaptiveSweepPolicyAdjuster(0.25),
                        new LabelAdaptiveSweepPolicyAdjuster(new HashMap<>(Map.of("west", 1.22, "south", 0.82))),
                        new MinimumAdaptiveSweepPolicyAdjuster(21.2),
                        new AdaptiveSweepPolicyCapacityOffsetAdjuster(0.92))),
                new ArrayList<>(),
                3.2,
                68137.4);
    }
}
