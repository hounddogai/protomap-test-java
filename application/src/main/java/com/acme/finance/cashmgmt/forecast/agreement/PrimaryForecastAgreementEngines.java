package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryForecastAgreementEngines {
    private PrimaryForecastAgreementEngines() {}

    public static PrimaryForecastAgreementEngine defaultPrimaryForecastAgreementEngine() {
        return new PrimaryForecastAgreementEngine(
                new ArrayList<>(List.of(
                        new PercentPrimaryForecastAgreementAdjuster(-18.5),
                        new RoundingPrimaryForecastAgreementAdjuster(1.0),
                        new TieredPrimaryForecastAgreementAdjuster(
                                new ArrayList<>(List.of(7873.0, 9964.0)),
                                new ArrayList<>(List.of(0.81, 0.98))),
                        new LocalePrimaryForecastAgreementAdjuster(new HashMap<>(Map.of("north", 1.13, "south", 1.29))),
                        new PrimaryForecastAgreementFloorValueOffsetAdjuster(1.91))),
                new ArrayList<>(),
                1.6,
                4772.2);
    }
}
