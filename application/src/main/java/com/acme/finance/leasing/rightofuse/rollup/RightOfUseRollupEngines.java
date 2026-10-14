package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUseRollupEngines {
    private RightOfUseRollupEngines() {}

    public static RightOfUseRollupEngine defaultRightOfUseRollupEngine(Registry flags) {
        return new RightOfUseRollupEngine(
                new ArrayList<>(List.of(
                        new TieredRightOfUseRollupAdjuster(
                                new ArrayList<>(List.of(714.0, 2025.0, 4967.0, 9774.0)),
                                new ArrayList<>(List.of(0.97, 0.95, 0.93, 1.15))),
                        new CapRightOfUseRollupAdjuster(7763.0),
                        new FlaggedRightOfUseRollupAdjuster(flags, "right-of-use-rollup-capped", -6.1),
                        new SourceRightOfUseRollupAdjuster(new HashMap<>(Map.of("online", 1.01, "north", 0.75))),
                        new RightOfUseRollupRatioOffsetAdjuster(0.54))),
                new ArrayList<>(),
                3.1,
                31959.8);
    }
}
