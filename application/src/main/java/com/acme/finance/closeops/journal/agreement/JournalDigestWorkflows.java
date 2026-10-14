package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class JournalDigestWorkflows {
    private JournalDigestWorkflows() {}

    public static JournalDigestManager newJournalDigestManager(JournalDigestStore store, Clock clock, Registry flags) {
        return new JournalDigestManager(
                store,
                JournalDigestRules.defaultJournalDigestValidator(),
                clock,
                new ArrayList<>(),
                JournalDigestEngines.defaultJournalDigestEngine(flags));
    }
}
