package com.acme.finance.closeops.journal.milestone;

import java.util.ArrayList;
import java.util.List;

public final class JournalMilestoneEngines {
    private JournalMilestoneEngines() {}

    public static JournalMilestoneEngine defaultJournalMilestoneEngine() {
        return new JournalMilestoneEngine(
                new ArrayList<>(List.of(
                        new RoundingJournalMilestoneAdjuster(0.25),
                        new PercentJournalMilestoneAdjuster(-10.4),
                        new JournalMilestoneAmountOffsetAdjuster(1.83))),
                new ArrayList<>(),
                2.7,
                87959.3);
    }
}
