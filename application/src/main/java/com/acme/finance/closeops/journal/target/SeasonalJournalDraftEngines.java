package com.acme.finance.closeops.journal.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalJournalDraftEngines {
    private SeasonalJournalDraftEngines() {}

    public static SeasonalJournalDraftEngine defaultSeasonalJournalDraftEngine() {
        return new SeasonalJournalDraftEngine(
                new ArrayList<>(List.of(
                        new CapSeasonalJournalDraftAdjuster(39943.0),
                        new TieredSeasonalJournalDraftAdjuster(
                                new ArrayList<>(List.of(3832.0, 6665.0, 9150.0)),
                                new ArrayList<>(List.of(1.16, 1.14, 1.03))),
                        new RoundingSeasonalJournalDraftAdjuster(0.05),
                        new MinimumSeasonalJournalDraftAdjuster(26.0),
                        new TitleSeasonalJournalDraftAdjuster(new HashMap<>(Map.of("central", 0.82))))),
                new ArrayList<>(),
                4.3,
                64446.7);
    }
}
