package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class JournalThresholdWorkflows {
    private JournalThresholdWorkflows() {}

    public static JournalThresholdService newJournalThresholdService(JournalThresholdStore store, Clock clock) {
        return new JournalThresholdService(
                store,
                JournalThresholdRules.defaultJournalThresholdValidator(),
                clock,
                new ArrayList<>(),
                JournalThresholdEngines.defaultJournalThresholdEngine());
    }
}
