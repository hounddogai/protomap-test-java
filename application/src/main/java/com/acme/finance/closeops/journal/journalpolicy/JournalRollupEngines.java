package com.acme.finance.closeops.journal.journalpolicy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalRollupEngines {
    private JournalRollupEngines() {}

    public static JournalRollupEngine defaultJournalRollupEngine() {
        return new JournalRollupEngine(
                new ArrayList<>(List.of(
                        new RegionJournalRollupAdjuster(new HashMap<>(Map.of("east", 0.71, "online", 1.17, "north", 0.77))),
                        new PercentJournalRollupAdjuster(-15.3),
                        new TieredJournalRollupAdjuster(
                                new ArrayList<>(List.of(1892.0, 2417.0, 2773.0, 5851.0)),
                                new ArrayList<>(List.of(1.03, 0.82, 0.91, 1.06))))),
                new ArrayList<>(),
                1.2,
                82859.5);
    }
}
