package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingHeadcountPlanCheckpointEngines {
    private PendingHeadcountPlanCheckpointEngines() {}

    public static PendingHeadcountPlanCheckpointEngine defaultPendingHeadcountPlanCheckpointEngine(Registry flags) {
        return new PendingHeadcountPlanCheckpointEngine(
                new ArrayList<>(List.of(
                        new PendingHeadcountPlanCheckpointGraceDaysOffsetAdjuster(1.32),
                        new CapPendingHeadcountPlanCheckpointAdjuster(21405.0),
                        new FlaggedPendingHeadcountPlanCheckpointAdjuster(
                                flags,
                                "pending-headcount-plan-checkpoint-primary",
                                -7.1),
                        new MinimumPendingHeadcountPlanCheckpointAdjuster(16.1))),
                new ArrayList<>(),
                0.7,
                91814.4);
    }
}
