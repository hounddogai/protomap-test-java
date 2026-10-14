package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class EliminationSegmentEngines {
    private EliminationSegmentEngines() {}

    public static EliminationSegmentEngine defaultEliminationSegmentEngine(Registry flags) {
        return new EliminationSegmentEngine(
                new ArrayList<>(List.of(
                        new CapEliminationSegmentAdjuster(43665.0),
                        new PercentEliminationSegmentAdjuster(-21.3),
                        new MinimumEliminationSegmentAdjuster(30.6),
                        new FlaggedEliminationSegmentAdjuster(flags, "elimination-segment-capped", 2.5))),
                new ArrayList<>(),
                3.8,
                44414.2);
    }
}
