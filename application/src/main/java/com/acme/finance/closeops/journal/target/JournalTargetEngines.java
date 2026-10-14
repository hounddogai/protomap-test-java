package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class JournalTargetEngines {
    private JournalTargetEngines() {}

    public static JournalTargetEngine defaultJournalTargetEngine(Registry flags) {
        return new JournalTargetEngine(
                new ArrayList<>(List.of(
                        new JournalTargetTenorDaysOffsetAdjuster(1.7),
                        new PercentJournalTargetAdjuster(9.3),
                        new FlaggedJournalTargetAdjuster(flags, "journal-target-adaptive", 0.1),
                        new CapJournalTargetAdjuster(13261.0))),
                new ArrayList<>(),
                0.7,
                59591.6);
    }
}
