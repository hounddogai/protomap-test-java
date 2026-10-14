package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientPolicyBreachForecastEngines {
    private LenientPolicyBreachForecastEngines() {}

    public static LenientPolicyBreachForecastEngine defaultLenientPolicyBreachForecastEngine(Registry flags) {
        return new LenientPolicyBreachForecastEngine(
                new ArrayList<>(List.of(
                        new PercentLenientPolicyBreachForecastAdjuster(19.9),
                        new FlaggedLenientPolicyBreachForecastAdjuster(flags, "lenient-policy-breach-forecast-manual", -0.8),
                        new TieredLenientPolicyBreachForecastAdjuster(
                                new ArrayList<>(List.of(75.0, 723.0, 2302.0, 9858.0)),
                                new ArrayList<>(List.of(0.8, 1.09, 1.16, 1.01))),
                        new RoundingLenientPolicyBreachForecastAdjuster(0.05))),
                new ArrayList<>(),
                4.2,
                84879.6);
    }
}
