package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingJournalBaselineEngines {
    private PendingJournalBaselineEngines() {}

    public static PendingJournalBaselineEngine defaultPendingJournalBaselineEngine(Registry flags) {
        return new PendingJournalBaselineEngine(
                new ArrayList<>(List.of(
                        new MinimumPendingJournalBaselineAdjuster(38.3),
                        new FlaggedPendingJournalBaselineAdjuster(flags, "pending-journal-baseline-default", 5.1),
                        new PendingJournalBaselineInterestRateOffsetAdjuster(1.6))),
                new ArrayList<>(),
                2.9,
                60176.4);
    }
}
