package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantCheckpointEngines {
    private CovenantCheckpointEngines() {}

    public static CovenantCheckpointEngine defaultCovenantCheckpointEngine(Registry flags) {
        return new CovenantCheckpointEngine(
                new ArrayList<>(List.of(
                        new FlaggedCovenantCheckpointAdjuster(flags, "covenant-checkpoint-strict", 9.6),
                        new CovenantCheckpointFloorValueOffsetAdjuster(0.81),
                        new PercentCovenantCheckpointAdjuster(-9.8),
                        new SegmentCovenantCheckpointAdjuster(new HashMap<>(Map.of("south", 1.3, "east", 1.36))),
                        new RoundingCovenantCheckpointAdjuster(1.0),
                        new TieredCovenantCheckpointAdjuster(
                                new ArrayList<>(List.of(1762.0, 5143.0, 9628.0)),
                                new ArrayList<>(List.of(1.07, 1.1, 0.87))))),
                new ArrayList<>(),
                0.3,
                86992.2);
    }
}
