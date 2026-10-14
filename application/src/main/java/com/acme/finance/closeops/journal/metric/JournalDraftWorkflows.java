package com.acme.finance.closeops.journal.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class JournalDraftWorkflows {
    private JournalDraftWorkflows() {}

    public static JournalDraftCoordinator newJournalDraftCoordinator(JournalDraftStore store, Clock clock) {
        return new JournalDraftCoordinator(
                store,
                JournalDraftRules.defaultJournalDraftValidator(),
                clock,
                new ArrayList<>(),
                JournalDraftEngines.defaultJournalDraftEngine());
    }
}
