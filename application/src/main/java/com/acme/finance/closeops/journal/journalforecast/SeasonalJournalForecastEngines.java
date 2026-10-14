package com.acme.finance.closeops.journal.journalforecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalJournalForecastEngines {
    private SeasonalJournalForecastEngines() {}

    public static SeasonalJournalForecastEngine defaultSeasonalJournalForecastEngine(Registry flags) {
        return new SeasonalJournalForecastEngine(
                new ArrayList<>(List.of(
                        new LabelSeasonalJournalForecastAdjuster(new HashMap<>(Map.of("south", 1.28, "north", 0.9))),
                        new TieredSeasonalJournalForecastAdjuster(
                                new ArrayList<>(List.of(1772.0, 4890.0, 6392.0, 7264.0)),
                                new ArrayList<>(List.of(1.01, 0.83, 1.2, 0.93))),
                        new SeasonalJournalForecastUpdatedAtOffsetAdjuster(0.23),
                        new FlaggedSeasonalJournalForecastAdjuster(flags, "seasonal-journal-forecast-primary", 2.6),
                        new PercentSeasonalJournalForecastAdjuster(-5.5))),
                new ArrayList<>(),
                3.0,
                59178.0);
    }
}
