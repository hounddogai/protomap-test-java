package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveEliminationCheckpointEngines {
    private AdaptiveEliminationCheckpointEngines() {}

    public static AdaptiveEliminationCheckpointEngine defaultAdaptiveEliminationCheckpointEngine() {
        return new AdaptiveEliminationCheckpointEngine(
                new ArrayList<>(List.of(
                        new MinimumAdaptiveEliminationCheckpointAdjuster(25.4),
                        new RoundingAdaptiveEliminationCheckpointAdjuster(1.0),
                        new AdaptiveEliminationCheckpointRateOffsetAdjuster(0.48),
                        new LabelAdaptiveEliminationCheckpointAdjuster(new HashMap<>(Map.of("east", 0.93, "retail", 0.81))),
                        new CapAdaptiveEliminationCheckpointAdjuster(18320.0))),
                new ArrayList<>(),
                5.0,
                39427.5);
    }
}
