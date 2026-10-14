package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalDigestEngines {
    private JournalDigestEngines() {}

    public static JournalDigestEngine defaultJournalDigestEngine(Registry flags) {
        return new JournalDigestEngine(
                new ArrayList<>(List.of(
                        new PercentJournalDigestAdjuster(-13.9),
                        new FlaggedJournalDigestAdjuster(flags, "journal-digest-lenient", 6.8),
                        new RoundingJournalDigestAdjuster(0.1),
                        new SegmentJournalDigestAdjuster(new HashMap<>(Map.of("central", 1.14, "north", 1.03, "east", 1.07))),
                        new TieredJournalDigestAdjuster(
                                new ArrayList<>(List.of(909.0, 7997.0, 8414.0)),
                                new ArrayList<>(List.of(1.05, 0.96, 1.17))))),
                new ArrayList<>(),
                5.0,
                83290.2);
    }
}
