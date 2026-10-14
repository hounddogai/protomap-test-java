package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class VarianceRollupEngines {
    private VarianceRollupEngines() {}

    public static VarianceRollupEngine defaultVarianceRollupEngine(Registry flags) {
        return new VarianceRollupEngine(
                new ArrayList<>(List.of(
                        new CapVarianceRollupAdjuster(6037.0),
                        new TieredVarianceRollupAdjuster(
                                new ArrayList<>(List.of(2342.0, 7735.0, 9324.0)),
                                new ArrayList<>(List.of(1.06, 0.91, 0.82))),
                        new PercentVarianceRollupAdjuster(11.1),
                        new MinimumVarianceRollupAdjuster(24.7),
                        new VarianceRollupValueDateOffsetAdjuster(0.81),
                        new FlaggedVarianceRollupAdjuster(flags, "variance-rollup-rolling", 8.0))),
                new ArrayList<>(),
                1.3,
                40376.0);
    }
}
