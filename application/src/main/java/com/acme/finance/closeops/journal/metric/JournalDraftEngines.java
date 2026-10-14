package com.acme.finance.closeops.journal.metric;

import java.util.ArrayList;
import java.util.List;

public final class JournalDraftEngines {
    private JournalDraftEngines() {}

    public static JournalDraftEngine defaultJournalDraftEngine() {
        return new JournalDraftEngine(
                new ArrayList<>(List.of(
                        new PercentJournalDraftAdjuster(10.8),
                        new MinimumJournalDraftAdjuster(42.1),
                        new JournalDraftEndsAtOffsetAdjuster(1.09))),
                new ArrayList<>(),
                0.7,
                13784.9);
    }
}
