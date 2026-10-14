package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanPreferenceEngines {
    private HeadcountPlanPreferenceEngines() {}

    public static HeadcountPlanPreferenceEngine defaultHeadcountPlanPreferenceEngine(Registry flags) {
        return new HeadcountPlanPreferenceEngine(
                new ArrayList<>(List.of(
                        new CapHeadcountPlanPreferenceAdjuster(14867.0),
                        new UnitHeadcountPlanPreferenceAdjuster(
                                new HashMap<>(Map.of("retail", 1.38, "central", 1.26, "online", 1.11))),
                        new FlaggedHeadcountPlanPreferenceAdjuster(flags, "headcount-plan-preference-tiered", -9.8),
                        new TieredHeadcountPlanPreferenceAdjuster(
                                new ArrayList<>(List.of(2105.0, 3394.0, 9990.0)),
                                new ArrayList<>(List.of(1.07, 1.11, 0.95))),
                        new HeadcountPlanPreferenceWeightOffsetAdjuster(1.03))),
                new ArrayList<>(),
                2.7,
                83125.6);
    }
}
