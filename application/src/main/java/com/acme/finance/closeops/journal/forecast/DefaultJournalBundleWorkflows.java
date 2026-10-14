package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DefaultJournalBundleWorkflows {
    private DefaultJournalBundleWorkflows() {}

    public static DefaultJournalBundleManager newDefaultJournalBundleManager(DefaultJournalBundleStore store, Clock clock, Registry flags) {
        return new DefaultJournalBundleManager(
                store,
                DefaultJournalBundleRules.defaultDefaultJournalBundleValidator(),
                clock,
                new ArrayList<>(),
                DefaultJournalBundleEngines.defaultDefaultJournalBundleEngine(flags));
    }
}
