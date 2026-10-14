package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class JournalBaselineWorkflows {
    private JournalBaselineWorkflows() {}

    public static JournalBaselineCoordinator newJournalBaselineCoordinator(JournalBaselineStore store, Clock clock) {
        return new JournalBaselineCoordinator(
                store,
                JournalBaselineRules.defaultJournalBaselineValidator(),
                clock,
                new ArrayList<>(),
                JournalBaselineEngines.defaultJournalBaselineEngine());
    }
}
