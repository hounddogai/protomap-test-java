package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictLimitBreachEstimateEngines {
    private StrictLimitBreachEstimateEngines() {}

    public static StrictLimitBreachEstimateEngine defaultStrictLimitBreachEstimateEngine(Registry flags) {
        return new StrictLimitBreachEstimateEngine(
                new ArrayList<>(List.of(
                        new StrictLimitBreachEstimateRetriesOffsetAdjuster(0.82),
                        new FlaggedStrictLimitBreachEstimateAdjuster(flags, "strict-limit-breach-estimate-lenient", 5.2),
                        new TieredStrictLimitBreachEstimateAdjuster(
                                new ArrayList<>(List.of(4506.0, 4926.0, 9132.0)),
                                new ArrayList<>(List.of(0.89, 1.05, 0.93))),
                        new CapStrictLimitBreachEstimateAdjuster(21102.0),
                        new RoundingStrictLimitBreachEstimateAdjuster(5.0),
                        new PercentStrictLimitBreachEstimateAdjuster(-20.3))),
                new ArrayList<>(),
                0.7,
                54399.1);
    }
}
