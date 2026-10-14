package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class JournalTargetWorkflows {
    private JournalTargetWorkflows() {}

    public static JournalTargetManager newJournalTargetManager(JournalTargetStore store, Clock clock, Registry flags) {
        return new JournalTargetManager(
                store,
                JournalTargetRules.defaultJournalTargetValidator(),
                clock,
                new ArrayList<>(),
                JournalTargetEngines.defaultJournalTargetEngine(flags));
    }
}
