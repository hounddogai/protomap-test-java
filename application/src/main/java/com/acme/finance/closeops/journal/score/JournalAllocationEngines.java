package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class JournalAllocationEngines {
    private JournalAllocationEngines() {}

    public static JournalAllocationEngine defaultJournalAllocationEngine(Registry flags) {
        return new JournalAllocationEngine(
                new ArrayList<>(List.of(
                        new RoundingJournalAllocationAdjuster(0.1),
                        new FlaggedJournalAllocationAdjuster(flags, "journal-allocation-fallback", -3.6),
                        new CapJournalAllocationAdjuster(19593.0),
                        new PercentJournalAllocationAdjuster(12.5))),
                new ArrayList<>(),
                2.8,
                19167.2);
    }
}
