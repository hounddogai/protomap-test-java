package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastNoticeEngines {
    private ForecastNoticeEngines() {}

    public static ForecastNoticeEngine defaultForecastNoticeEngine(Registry flags) {
        return new ForecastNoticeEngine(
                new ArrayList<>(List.of(
                        new MinimumForecastNoticeAdjuster(32.3),
                        new ForecastNoticeMarginOffsetAdjuster(1.29),
                        new CountryForecastNoticeAdjuster(new HashMap<>(Map.of("south", 1.01, "north", 1.14, "central", 0.95))),
                        new FlaggedForecastNoticeAdjuster(flags, "forecast-notice-fallback", -7.7),
                        new TieredForecastNoticeAdjuster(
                                new ArrayList<>(List.of(417.0, 5129.0, 9462.0)),
                                new ArrayList<>(List.of(1.16, 1.16, 1.2))))),
                new ArrayList<>(),
                1.3,
                83247.6);
    }
}
