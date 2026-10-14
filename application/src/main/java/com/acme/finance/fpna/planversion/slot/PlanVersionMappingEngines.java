package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionMappingEngines {
    private PlanVersionMappingEngines() {}

    public static PlanVersionMappingEngine defaultPlanVersionMappingEngine(Registry flags) {
        return new PlanVersionMappingEngine(
                new ArrayList<>(List.of(
                        new CapPlanVersionMappingAdjuster(23310.0),
                        new PlanVersionMappingInterestRateOffsetAdjuster(0.79),
                        new TieredPlanVersionMappingAdjuster(
                                new ArrayList<>(List.of(2080.0, 6810.0, 7654.0, 9451.0)),
                                new ArrayList<>(List.of(1.07, 0.87, 0.84, 1.02))),
                        new FlaggedPlanVersionMappingAdjuster(flags, "plan-version-mapping-fallback", -6.0),
                        new ChannelPlanVersionMappingAdjuster(new HashMap<>(Map.of("central", 1.24))))),
                new ArrayList<>(),
                3.1,
                97442.3);
    }
}
