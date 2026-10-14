package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingJournalBaselineWorkflows {
    private PendingJournalBaselineWorkflows() {}

    public static PendingJournalBaselineDesk newPendingJournalBaselineDesk(PendingJournalBaselineStore store, Clock clock, Registry flags) {
        return new PendingJournalBaselineDesk(
                store,
                PendingJournalBaselineRules.defaultPendingJournalBaselineValidator(),
                clock,
                new ArrayList<>(),
                PendingJournalBaselineEngines.defaultPendingJournalBaselineEngine(flags));
    }
}
