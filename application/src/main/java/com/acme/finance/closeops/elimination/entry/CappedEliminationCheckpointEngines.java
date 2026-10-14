package com.acme.finance.closeops.elimination.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedEliminationCheckpointEngines {
    private CappedEliminationCheckpointEngines() {}

    public static CappedEliminationCheckpointEngine defaultCappedEliminationCheckpointEngine(Registry flags) {
        return new CappedEliminationCheckpointEngine(
                new ArrayList<>(List.of(
                        new FlaggedCappedEliminationCheckpointAdjuster(flags, "capped-elimination-checkpoint-adaptive", -6.5),
                        new TieredCappedEliminationCheckpointAdjuster(
                                new ArrayList<>(List.of(5231.0, 6193.0, 8888.0)),
                                new ArrayList<>(List.of(0.96, 0.85, 1.07))),
                        new CappedEliminationCheckpointExposureOffsetAdjuster(0.45),
                        new MinimumCappedEliminationCheckpointAdjuster(4.2),
                        new LabelCappedEliminationCheckpointAdjuster(
                                new HashMap<>(Map.of("retail", 0.84, "central", 1.27, "north", 1.36))))),
                new ArrayList<>(),
                3.8,
                96333.4);
    }
}
