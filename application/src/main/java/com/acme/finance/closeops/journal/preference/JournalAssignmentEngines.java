package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class JournalAssignmentEngines {
    private JournalAssignmentEngines() {}

    public static JournalAssignmentEngine defaultJournalAssignmentEngine(Registry flags) {
        return new JournalAssignmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedJournalAssignmentAdjuster(flags, "journal-assignment-manual", -0.9),
                        new PercentJournalAssignmentAdjuster(-10.3),
                        new MinimumJournalAssignmentAdjuster(10.6))),
                new ArrayList<>(),
                0.2,
                67243.6);
    }
}
