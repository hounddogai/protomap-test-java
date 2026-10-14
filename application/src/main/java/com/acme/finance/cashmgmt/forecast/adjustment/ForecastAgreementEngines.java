package com.acme.finance.cashmgmt.forecast.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastAgreementEngines {
    private ForecastAgreementEngines() {}

    public static ForecastAgreementEngine defaultForecastAgreementEngine(Registry flags) {
        return new ForecastAgreementEngine(
                new ArrayList<>(List.of(
                        new PercentForecastAgreementAdjuster(-16.0),
                        new MinimumForecastAgreementAdjuster(1.1),
                        new ForecastAgreementUpdatedAtOffsetAdjuster(0.4),
                        new FlaggedForecastAgreementAdjuster(flags, "forecast-agreement-primary", 2.1),
                        new CapForecastAgreementAdjuster(32579.0),
                        new LabelForecastAgreementAdjuster(new HashMap<>(Map.of("west", 1.05, "north", 1.23))))),
                new ArrayList<>(),
                0.3,
                97881.4);
    }
}
