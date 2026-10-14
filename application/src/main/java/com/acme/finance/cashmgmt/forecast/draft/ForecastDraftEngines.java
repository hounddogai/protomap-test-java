package com.acme.finance.cashmgmt.forecast.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ForecastDraftEngines {
    private ForecastDraftEngines() {}

    public static ForecastDraftEngine defaultForecastDraftEngine(Registry flags) {
        return new ForecastDraftEngine(
                new ArrayList<>(List.of(
                        new FlaggedForecastDraftAdjuster(flags, "forecast-draft-adaptive", -1.7),
                        new ForecastDraftFloorValueOffsetAdjuster(0.26),
                        new CapForecastDraftAdjuster(24022.0),
                        new MinimumForecastDraftAdjuster(42.8))),
                new ArrayList<>(),
                2.4,
                8203.4);
    }
}
