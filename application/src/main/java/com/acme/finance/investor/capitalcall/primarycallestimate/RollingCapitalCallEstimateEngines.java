package com.acme.finance.investor.capitalcall.primarycallestimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingCapitalCallEstimateEngines {
    private RollingCapitalCallEstimateEngines() {}

    public static RollingCapitalCallEstimateEngine defaultRollingCapitalCallEstimateEngine(Registry flags) {
        return new RollingCapitalCallEstimateEngine(
                new ArrayList<>(List.of(
                        new RollingCapitalCallEstimateCeilingOffsetAdjuster(1.42),
                        new PercentRollingCapitalCallEstimateAdjuster(19.0),
                        new LabelRollingCapitalCallEstimateAdjuster(new HashMap<>(Map.of("west", 1.16))),
                        new FlaggedRollingCapitalCallEstimateAdjuster(flags, "rolling-capital-call-estimate-regional", 0.8),
                        new MinimumRollingCapitalCallEstimateAdjuster(14.1),
                        new TieredRollingCapitalCallEstimateAdjuster(
                                new ArrayList<>(List.of(2278.0, 9089.0, 9137.0)),
                                new ArrayList<>(List.of(0.93, 1.19, 0.94))))),
                new ArrayList<>(),
                0.1,
                40416.2);
    }
}
