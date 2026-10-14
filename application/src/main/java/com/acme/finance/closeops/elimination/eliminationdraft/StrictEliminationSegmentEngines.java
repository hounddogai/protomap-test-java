package com.acme.finance.closeops.elimination.eliminationdraft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictEliminationSegmentEngines {
    private StrictEliminationSegmentEngines() {}

    public static StrictEliminationSegmentEngine defaultStrictEliminationSegmentEngine(Registry flags) {
        return new StrictEliminationSegmentEngine(
                new ArrayList<>(List.of(
                        new TieredStrictEliminationSegmentAdjuster(
                                new ArrayList<>(List.of(2676.0, 5605.0, 9627.0)),
                                new ArrayList<>(List.of(1.18, 0.84, 0.99))),
                        new RoundingStrictEliminationSegmentAdjuster(5.0),
                        new CapStrictEliminationSegmentAdjuster(49199.0),
                        new RegionStrictEliminationSegmentAdjuster(new HashMap<>(Map.of("online", 1.14))),
                        new FlaggedStrictEliminationSegmentAdjuster(flags, "strict-elimination-segment-legacy", 10.0))),
                new ArrayList<>(),
                2.9,
                25668.0);
    }
}
