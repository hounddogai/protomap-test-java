package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryHeadcountPlanCheckpointEngines {
    private PrimaryHeadcountPlanCheckpointEngines() {}

    public static PrimaryHeadcountPlanCheckpointEngine defaultPrimaryHeadcountPlanCheckpointEngine(Registry flags) {
        return new PrimaryHeadcountPlanCheckpointEngine(
                new ArrayList<>(List.of(
                        new RoundingPrimaryHeadcountPlanCheckpointAdjuster(0.1),
                        new MinimumPrimaryHeadcountPlanCheckpointAdjuster(27.9),
                        new FlaggedPrimaryHeadcountPlanCheckpointAdjuster(
                                flags,
                                "primary-headcount-plan-checkpoint-default",
                                7.6),
                        new TitlePrimaryHeadcountPlanCheckpointAdjuster(new HashMap<>(Map.of("west", 0.78))),
                        new CapPrimaryHeadcountPlanCheckpointAdjuster(8525.0))),
                new ArrayList<>(),
                0.7,
                49328.7);
    }
}
