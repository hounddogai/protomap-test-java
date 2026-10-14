package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LegacyHeadcountPlanTierEngines {
    private LegacyHeadcountPlanTierEngines() {}

    public static LegacyHeadcountPlanTierEngine defaultLegacyHeadcountPlanTierEngine(Registry flags) {
        return new LegacyHeadcountPlanTierEngine(
                new ArrayList<>(List.of(
                        new CapLegacyHeadcountPlanTierAdjuster(35298.0),
                        new LegacyHeadcountPlanTierSequenceOffsetAdjuster(0.78),
                        new FlaggedLegacyHeadcountPlanTierAdjuster(flags, "legacy-headcount-plan-tier-manual", -7.1),
                        new TieredLegacyHeadcountPlanTierAdjuster(
                                new ArrayList<>(List.of(6232.0, 8048.0, 8590.0)),
                                new ArrayList<>(List.of(0.98, 1.13, 0.98))))),
                new ArrayList<>(),
                2.3,
                80621.4);
    }
}
