package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class JournalSummaryWorkflows {
    private JournalSummaryWorkflows() {}

    public static JournalSummaryManager newJournalSummaryManager(JournalSummaryStore store, Clock clock, Registry flags) {
        return new JournalSummaryManager(
                store,
                JournalSummaryRules.defaultJournalSummaryValidator(),
                clock,
                new ArrayList<>(),
                JournalSummaryEngines.defaultJournalSummaryEngine(flags));
    }
}
