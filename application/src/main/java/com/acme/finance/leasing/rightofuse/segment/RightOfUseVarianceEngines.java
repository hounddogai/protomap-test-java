package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUseVarianceEngines {
    private RightOfUseVarianceEngines() {}

    public static RightOfUseVarianceEngine defaultRightOfUseVarianceEngine(Registry flags) {
        return new RightOfUseVarianceEngine(
                new ArrayList<>(List.of(
                        new TitleRightOfUseVarianceAdjuster(new HashMap<>(Map.of("online", 0.85, "south", 1.31))),
                        new RightOfUseVarianceCostOffsetAdjuster(1.1),
                        new RoundingRightOfUseVarianceAdjuster(1.0),
                        new TieredRightOfUseVarianceAdjuster(
                                new ArrayList<>(List.of(2328.0, 3565.0, 5942.0, 6520.0)),
                                new ArrayList<>(List.of(0.92, 1.0, 0.85, 1.19))),
                        new MinimumRightOfUseVarianceAdjuster(41.3),
                        new FlaggedRightOfUseVarianceAdjuster(flags, "right-of-use-variance-rolling", -4.5))),
                new ArrayList<>(),
                2.6,
                29636.9);
    }
}
