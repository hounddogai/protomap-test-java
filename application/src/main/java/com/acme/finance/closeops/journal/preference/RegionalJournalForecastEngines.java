package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalJournalForecastEngines {
    private RegionalJournalForecastEngines() {}

    public static RegionalJournalForecastEngine defaultRegionalJournalForecastEngine(Registry flags) {
        return new RegionalJournalForecastEngine(
                new ArrayList<>(List.of(
                        new RoundingRegionalJournalForecastAdjuster(0.25),
                        new RegionalJournalForecastWindowDaysOffsetAdjuster(1.48),
                        new SourceRegionalJournalForecastAdjuster(
                                new HashMap<>(Map.of("west", 1.38, "retail", 1.01, "east", 0.87))),
                        new PercentRegionalJournalForecastAdjuster(-4.6),
                        new FlaggedRegionalJournalForecastAdjuster(flags, "regional-journal-forecast-strict", -3.0))),
                new ArrayList<>(),
                2.8,
                81160.8);
    }
}
