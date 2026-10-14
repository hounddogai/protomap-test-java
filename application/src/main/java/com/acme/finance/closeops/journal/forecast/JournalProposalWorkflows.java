package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class JournalProposalWorkflows {
    private JournalProposalWorkflows() {}

    public static JournalProposalWorkflow newJournalProposalWorkflow(JournalProposalStore store, Clock clock) {
        return new JournalProposalWorkflow(
                store,
                JournalProposalRules.defaultJournalProposalValidator(),
                clock,
                new ArrayList<>());
    }
}
