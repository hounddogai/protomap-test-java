package com.acme.finance.closeops.journal.journalforecast;

import java.util.ArrayList;
import java.util.List;

public final class JournalEstimateEngines {
    private JournalEstimateEngines() {}

    public static JournalEstimateEngine defaultJournalEstimateEngine() {
        return new JournalEstimateEngine(
                new ArrayList<>(List.of(
                        new PercentJournalEstimateAdjuster(-1.7),
                        new CapJournalEstimateAdjuster(39731.0),
                        new TieredJournalEstimateAdjuster(
                                new ArrayList<>(List.of(4205.0, 4376.0, 8573.0)),
                                new ArrayList<>(List.of(0.86, 1.11, 0.83))))),
                new ArrayList<>(),
                0.8,
                90844.8);
    }
}
