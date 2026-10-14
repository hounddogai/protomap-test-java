package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastScheduleEngines {
    private ForecastScheduleEngines() {}

    public static ForecastScheduleEngine defaultForecastScheduleEngine(Registry flags) {
        return new ForecastScheduleEngine(
                new ArrayList<>(List.of(
                        new ChannelForecastScheduleAdjuster(new HashMap<>(Map.of("online", 1.23, "central", 1.13))),
                        new PercentForecastScheduleAdjuster(-17.5),
                        new FlaggedForecastScheduleAdjuster(flags, "forecast-schedule-scheduled", 8.6),
                        new CapForecastScheduleAdjuster(48448.0))),
                new ArrayList<>(),
                3.0,
                30109.7);
    }
}
