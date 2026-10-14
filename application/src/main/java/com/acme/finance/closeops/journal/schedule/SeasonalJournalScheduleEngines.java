package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalJournalScheduleEngines {
    private SeasonalJournalScheduleEngines() {}

    public static SeasonalJournalScheduleEngine defaultSeasonalJournalScheduleEngine() {
        return new SeasonalJournalScheduleEngine(
                new ArrayList<>(List.of(
                        new SeasonalJournalScheduleRetriesOffsetAdjuster(0.94),
                        new PercentSeasonalJournalScheduleAdjuster(-20.8),
                        new MinimumSeasonalJournalScheduleAdjuster(37.4))),
                new ArrayList<>(),
                0.3,
                96804.4);
    }
}
