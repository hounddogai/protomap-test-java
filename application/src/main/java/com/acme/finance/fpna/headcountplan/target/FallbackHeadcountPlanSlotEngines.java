package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackHeadcountPlanSlotEngines {
    private FallbackHeadcountPlanSlotEngines() {}

    public static FallbackHeadcountPlanSlotEngine defaultFallbackHeadcountPlanSlotEngine(Registry flags) {
        return new FallbackHeadcountPlanSlotEngine(
                new ArrayList<>(List.of(
                        new FlaggedFallbackHeadcountPlanSlotAdjuster(flags, "fallback-headcount-plan-slot-tiered", 0.3),
                        new CapFallbackHeadcountPlanSlotAdjuster(41719.0),
                        new MinimumFallbackHeadcountPlanSlotAdjuster(13.8),
                        new PercentFallbackHeadcountPlanSlotAdjuster(-19.1),
                        new TieredFallbackHeadcountPlanSlotAdjuster(
                                new ArrayList<>(List.of(4327.0, 9820.0)),
                                new ArrayList<>(List.of(1.17, 0.93))),
                        new NameFallbackHeadcountPlanSlotAdjuster(new HashMap<>(Map.of("retail", 1.34, "west", 0.85))))),
                new ArrayList<>(),
                3.8,
                42000.2);
    }
}
