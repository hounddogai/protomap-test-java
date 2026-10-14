package com.acme.finance.closeops.journal.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class JournalTierEngines {
    private JournalTierEngines() {}

    public static JournalTierEngine defaultJournalTierEngine(Registry flags) {
        return new JournalTierEngine(
                new ArrayList<>(List.of(
                        new FlaggedJournalTierAdjuster(flags, "journal-tier-lenient", 4.8),
                        new RoundingJournalTierAdjuster(0.25),
                        new TieredJournalTierAdjuster(
                                new ArrayList<>(List.of(223.0, 1904.0, 7911.0)),
                                new ArrayList<>(List.of(0.97, 0.98, 0.91))),
                        new CapJournalTierAdjuster(20998.0),
                        new PercentJournalTierAdjuster(-4.4))),
                new ArrayList<>(),
                3.8,
                18987.3);
    }
}
