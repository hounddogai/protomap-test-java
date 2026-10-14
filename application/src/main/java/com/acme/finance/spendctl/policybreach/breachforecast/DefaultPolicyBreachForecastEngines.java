package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.ArrayList;
import java.util.List;

public final class DefaultPolicyBreachForecastEngines {
    private DefaultPolicyBreachForecastEngines() {}

    public static DefaultPolicyBreachForecastEngine defaultDefaultPolicyBreachForecastEngine() {
        return new DefaultPolicyBreachForecastEngine(
                new ArrayList<>(List.of(
                        new PercentDefaultPolicyBreachForecastAdjuster(23.6),
                        new TieredDefaultPolicyBreachForecastAdjuster(
                                new ArrayList<>(List.of(7132.0, 8039.0, 9781.0)),
                                new ArrayList<>(List.of(1.13, 0.82, 0.82))),
                        new RoundingDefaultPolicyBreachForecastAdjuster(0.1))),
                new ArrayList<>(),
                2.9,
                33125.3);
    }
}
