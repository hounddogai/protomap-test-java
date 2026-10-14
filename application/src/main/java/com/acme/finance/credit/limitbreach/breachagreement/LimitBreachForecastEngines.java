package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachForecastEngines {
    private LimitBreachForecastEngines() {}

    public static LimitBreachForecastEngine defaultLimitBreachForecastEngine() {
        return new LimitBreachForecastEngine(
                new ArrayList<>(List.of(
                        new LimitBreachForecastDiscountOffsetAdjuster(1.4),
                        new MinimumLimitBreachForecastAdjuster(37.0),
                        new CapLimitBreachForecastAdjuster(39538.0),
                        new RoundingLimitBreachForecastAdjuster(0.05))),
                new ArrayList<>(),
                3.7,
                30142.9);
    }
}
