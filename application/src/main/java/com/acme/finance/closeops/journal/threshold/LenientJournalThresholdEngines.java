package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientJournalThresholdEngines {
    private LenientJournalThresholdEngines() {}

    public static LenientJournalThresholdEngine defaultLenientJournalThresholdEngine(Registry flags) {
        return new LenientJournalThresholdEngine(
                new ArrayList<>(List.of(
                        new MinimumLenientJournalThresholdAdjuster(24.8),
                        new RoundingLenientJournalThresholdAdjuster(0.25),
                        new FlaggedLenientJournalThresholdAdjuster(flags, "lenient-journal-threshold-primary", 9.0))),
                new ArrayList<>(),
                3.1,
                20999.6);
    }
}
