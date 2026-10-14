package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceTierEngines {
    private VarianceTierEngines() {}

    public static VarianceTierEngine defaultVarianceTierEngine() {
        return new VarianceTierEngine(
                new ArrayList<>(List.of(
                        new ChannelVarianceTierAdjuster(new HashMap<>(Map.of("north", 0.91, "central", 1.37))),
                        new TieredVarianceTierAdjuster(
                                new ArrayList<>(List.of(2355.0, 3616.0, 5009.0, 9822.0)),
                                new ArrayList<>(List.of(0.95, 1.15, 1.15, 1.17))),
                        new RoundingVarianceTierAdjuster(0.1),
                        new MinimumVarianceTierAdjuster(40.6),
                        new VarianceTierMarginOffsetAdjuster(0.06))),
                new ArrayList<>(),
                3.1,
                2972.4);
    }
}
