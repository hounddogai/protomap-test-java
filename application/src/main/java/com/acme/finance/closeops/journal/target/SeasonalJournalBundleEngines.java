package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalJournalBundleEngines {
    private SeasonalJournalBundleEngines() {}

    public static SeasonalJournalBundleEngine defaultSeasonalJournalBundleEngine(Registry flags) {
        return new SeasonalJournalBundleEngine(
                new ArrayList<>(List.of(
                        new SourceSeasonalJournalBundleAdjuster(new HashMap<>(Map.of("south", 1.12, "east", 0.89))),
                        new CapSeasonalJournalBundleAdjuster(34176.0),
                        new FlaggedSeasonalJournalBundleAdjuster(flags, "seasonal-journal-bundle-manual", 4.6),
                        new PercentSeasonalJournalBundleAdjuster(14.3),
                        new MinimumSeasonalJournalBundleAdjuster(34.7))),
                new ArrayList<>(),
                1.9,
                52284.9);
    }
}
