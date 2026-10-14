package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public final class JournalBaselineEngines {
    private JournalBaselineEngines() {}

    public static JournalBaselineEngine defaultJournalBaselineEngine() {
        return new JournalBaselineEngine(
                new ArrayList<>(List.of(
                        new MinimumJournalBaselineAdjuster(5.2),
                        new CapJournalBaselineAdjuster(41610.0),
                        new RoundingJournalBaselineAdjuster(5.0))),
                new ArrayList<>(),
                2.1,
                48344.4);
    }
}
