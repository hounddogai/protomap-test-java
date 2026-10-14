package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientLimitBreachEstimateEngines {
    private LenientLimitBreachEstimateEngines() {}

    public static LenientLimitBreachEstimateEngine defaultLenientLimitBreachEstimateEngine(Registry flags) {
        return new LenientLimitBreachEstimateEngine(
                new ArrayList<>(List.of(
                        new PercentLenientLimitBreachEstimateAdjuster(-6.5),
                        new FlaggedLenientLimitBreachEstimateAdjuster(flags, "lenient-limit-breach-estimate-lenient", -4.7),
                        new TieredLenientLimitBreachEstimateAdjuster(
                                new ArrayList<>(List.of(475.0, 4165.0, 8605.0, 9006.0)),
                                new ArrayList<>(List.of(0.89, 1.03, 1.09, 1.18))),
                        new LenientLimitBreachEstimateAttemptsOffsetAdjuster(0.85),
                        new CapLenientLimitBreachEstimateAdjuster(7197.0),
                        new LabelLenientLimitBreachEstimateAdjuster(
                                new HashMap<>(Map.of("south", 1.2, "west", 0.72, "central", 1.08))))),
                new ArrayList<>(),
                0.6,
                26404.8);
    }
}
