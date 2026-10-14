package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseScoreEngines {
    private PeriodCloseScoreEngines() {}

    public static PeriodCloseScoreEngine defaultPeriodCloseScoreEngine(Registry flags) {
        return new PeriodCloseScoreEngine(
                new ArrayList<>(List.of(
                        new TieredPeriodCloseScoreAdjuster(
                                new ArrayList<>(List.of(1884.0, 2778.0, 9878.0)),
                                new ArrayList<>(List.of(1.11, 0.81, 1.04))),
                        new FlaggedPeriodCloseScoreAdjuster(flags, "period-close-score-seasonal", 2.8),
                        new PeriodCloseScoreValueDateOffsetAdjuster(1.95),
                        new NamePeriodCloseScoreAdjuster(new HashMap<>(Map.of("retail", 0.79, "west", 0.96))),
                        new MinimumPeriodCloseScoreAdjuster(38.1))),
                new ArrayList<>(),
                4.4,
                16277.7);
    }
}
