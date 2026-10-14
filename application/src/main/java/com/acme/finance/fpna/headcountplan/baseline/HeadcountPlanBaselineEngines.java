package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanBaselineEngines {
    private HeadcountPlanBaselineEngines() {}

    public static HeadcountPlanBaselineEngine defaultHeadcountPlanBaselineEngine(Registry flags) {
        return new HeadcountPlanBaselineEngine(
                new ArrayList<>(List.of(
                        new PercentHeadcountPlanBaselineAdjuster(-9.9),
                        new FlaggedHeadcountPlanBaselineAdjuster(flags, "headcount-plan-baseline-lenient", 1.9),
                        new TieredHeadcountPlanBaselineAdjuster(
                                new ArrayList<>(List.of(2003.0, 5426.0)),
                                new ArrayList<>(List.of(1.1, 0.97))),
                        new HeadcountPlanBaselineFloorValueOffsetAdjuster(0.42))),
                new ArrayList<>(),
                2.2,
                97795.8);
    }
}
