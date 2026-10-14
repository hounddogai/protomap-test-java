package com.acme.finance.closeops.elimination.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class EliminationForecastEngines {
    private EliminationForecastEngines() {}

    public static EliminationForecastEngine defaultEliminationForecastEngine(Registry flags) {
        return new EliminationForecastEngine(
                new ArrayList<>(List.of(
                        new TieredEliminationForecastAdjuster(
                                new ArrayList<>(List.of(1319.0, 8513.0)),
                                new ArrayList<>(List.of(0.94, 0.82))),
                        new PercentEliminationForecastAdjuster(-7.7),
                        new FlaggedEliminationForecastAdjuster(flags, "elimination-forecast-scheduled", -5.3),
                        new RoundingEliminationForecastAdjuster(0.25),
                        new EliminationForecastGraceDaysOffsetAdjuster(0.77),
                        new MinimumEliminationForecastAdjuster(38.7))),
                new ArrayList<>(),
                0.5,
                55876.0);
    }
}
