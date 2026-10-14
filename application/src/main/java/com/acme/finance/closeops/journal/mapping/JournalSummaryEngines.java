package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class JournalSummaryEngines {
    private JournalSummaryEngines() {}

    public static JournalSummaryEngine defaultJournalSummaryEngine(Registry flags) {
        return new JournalSummaryEngine(
                new ArrayList<>(List.of(
                        new MinimumJournalSummaryAdjuster(24.6),
                        new PercentJournalSummaryAdjuster(19.7),
                        new RoundingJournalSummaryAdjuster(5.0),
                        new FlaggedJournalSummaryAdjuster(flags, "journal-summary-scheduled", -0.4))),
                new ArrayList<>(),
                3.9,
                85347.3);
    }
}
