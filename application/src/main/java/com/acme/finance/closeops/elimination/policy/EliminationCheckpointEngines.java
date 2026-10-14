package com.acme.finance.closeops.elimination.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EliminationCheckpointEngines {
    private EliminationCheckpointEngines() {}

    public static EliminationCheckpointEngine defaultEliminationCheckpointEngine() {
        return new EliminationCheckpointEngine(
                new ArrayList<>(List.of(
                        new RoundingEliminationCheckpointAdjuster(0.05),
                        new MinimumEliminationCheckpointAdjuster(33.2),
                        new EliminationCheckpointBookingDateOffsetAdjuster(0.25),
                        new CapEliminationCheckpointAdjuster(25052.0),
                        new TieredEliminationCheckpointAdjuster(
                                new ArrayList<>(List.of(267.0, 1191.0, 6854.0, 9198.0)),
                                new ArrayList<>(List.of(0.93, 1.11, 1.08, 0.87))),
                        new TitleEliminationCheckpointAdjuster(new HashMap<>(Map.of("west", 1.14))))),
                new ArrayList<>(),
                0.2,
                62969.3);
    }
}
