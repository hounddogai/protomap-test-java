package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class JournalManifestWorkflows {
    private JournalManifestWorkflows() {}

    public static JournalManifestWorkflow newJournalManifestWorkflow(JournalManifestStore store, Clock clock, Registry flags) {
        return new JournalManifestWorkflow(
                store,
                JournalManifestRules.defaultJournalManifestValidator(),
                clock,
                new ArrayList<>(),
                JournalManifestEngines.defaultJournalManifestEngine(flags));
    }
}
