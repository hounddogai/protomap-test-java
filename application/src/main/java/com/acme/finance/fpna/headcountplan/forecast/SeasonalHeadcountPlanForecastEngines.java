package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalHeadcountPlanForecastEngines {
    private SeasonalHeadcountPlanForecastEngines() {}

    public static SeasonalHeadcountPlanForecastEngine defaultSeasonalHeadcountPlanForecastEngine(Registry flags) {
        return new SeasonalHeadcountPlanForecastEngine(
                new ArrayList<>(List.of(
                        new PercentSeasonalHeadcountPlanForecastAdjuster(-0.3),
                        new FlaggedSeasonalHeadcountPlanForecastAdjuster(
                                flags,
                                "seasonal-headcount-plan-forecast-weighted",
                                7.5),
                        new RoundingSeasonalHeadcountPlanForecastAdjuster(1.0),
                        new TieredSeasonalHeadcountPlanForecastAdjuster(
                                new ArrayList<>(List.of(3071.0, 4829.0, 9445.0)),
                                new ArrayList<>(List.of(0.96, 1.05, 1.07))),
                        new SeasonalHeadcountPlanForecastAmountOffsetAdjuster(1.91))),
                new ArrayList<>(),
                2.6,
                41087.3);
    }
}
