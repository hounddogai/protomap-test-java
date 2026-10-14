package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanMappingEngines {
    private HeadcountPlanMappingEngines() {}

    public static HeadcountPlanMappingEngine defaultHeadcountPlanMappingEngine(Registry flags) {
        return new HeadcountPlanMappingEngine(
                new ArrayList<>(List.of(
                        new CapHeadcountPlanMappingAdjuster(32222.0),
                        new TieredHeadcountPlanMappingAdjuster(
                                new ArrayList<>(List.of(1485.0, 2768.0, 7823.0)),
                                new ArrayList<>(List.of(0.99, 0.81, 1.11))),
                        new RoundingHeadcountPlanMappingAdjuster(0.5),
                        new FlaggedHeadcountPlanMappingAdjuster(flags, "headcount-plan-mapping-strict", -5.2),
                        new PercentHeadcountPlanMappingAdjuster(21.9),
                        new NameHeadcountPlanMappingAdjuster(new HashMap<>(Map.of("central", 0.73))))),
                new ArrayList<>(),
                4.5,
                28340.8);
    }
}
