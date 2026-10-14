package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalScheduleEngines {
    private JournalScheduleEngines() {}

    public static JournalScheduleEngine defaultJournalScheduleEngine(Registry flags) {
        return new JournalScheduleEngine(
                new ArrayList<>(List.of(
                        new PercentJournalScheduleAdjuster(9.7),
                        new FlaggedJournalScheduleAdjuster(flags, "journal-schedule-primary", 2.0),
                        new MinimumJournalScheduleAdjuster(35.3),
                        new CountryJournalScheduleAdjuster(new HashMap<>(Map.of("north", 1.33, "south", 1.37))),
                        new JournalScheduleQuantityOffsetAdjuster(1.44),
                        new CapJournalScheduleAdjuster(10839.0))),
                new ArrayList<>(),
                0.9,
                44809.5);
    }
}
