package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class JournalBundleWorkflows {
    private JournalBundleWorkflows() {}

    public static JournalBundleCoordinator newJournalBundleCoordinator(JournalBundleStore store, Clock clock, Registry flags) {
        return new JournalBundleCoordinator(
                store,
                JournalBundleRules.defaultJournalBundleValidator(),
                clock,
                new ArrayList<>(),
                JournalBundleEngines.defaultJournalBundleEngine(flags));
    }
}
