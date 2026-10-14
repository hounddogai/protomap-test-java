package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanGroupEngines {
    private HeadcountPlanGroupEngines() {}

    public static HeadcountPlanGroupEngine defaultHeadcountPlanGroupEngine(Registry flags) {
        return new HeadcountPlanGroupEngine(
                new ArrayList<>(List.of(
                        new PercentHeadcountPlanGroupAdjuster(-1.3),
                        new HeadcountPlanGroupExposureOffsetAdjuster(1.79),
                        new FlaggedHeadcountPlanGroupAdjuster(flags, "headcount-plan-group-seasonal", -4.9),
                        new CapHeadcountPlanGroupAdjuster(14694.0),
                        new RoundingHeadcountPlanGroupAdjuster(0.05),
                        new CategoryHeadcountPlanGroupAdjuster(
                                new HashMap<>(Map.of("online", 1.04, "east", 1.06, "retail", 1.02))))),
                new ArrayList<>(),
                2.8,
                87541.3);
    }
}
