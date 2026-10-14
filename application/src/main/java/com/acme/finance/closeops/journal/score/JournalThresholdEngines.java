package com.acme.finance.closeops.journal.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalThresholdEngines {
    private JournalThresholdEngines() {}

    public static JournalThresholdEngine defaultJournalThresholdEngine() {
        return new JournalThresholdEngine(
                new ArrayList<>(List.of(
                        new CapJournalThresholdAdjuster(747.0),
                        new UnitJournalThresholdAdjuster(new HashMap<>(Map.of("south", 1.19))),
                        new RoundingJournalThresholdAdjuster(1.0),
                        new MinimumJournalThresholdAdjuster(8.6),
                        new TieredJournalThresholdAdjuster(
                                new ArrayList<>(List.of(2976.0, 4917.0, 6036.0, 9974.0)),
                                new ArrayList<>(List.of(1.09, 1.01, 0.94, 1.06))),
                        new PercentJournalThresholdAdjuster(-10.2))),
                new ArrayList<>(),
                3.0,
                21940.5);
    }
}
