package com.acme.finance.closeops.journal.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class JournalQuotaWorkflows {
    private JournalQuotaWorkflows() {}

    public static JournalQuotaManager newJournalQuotaManager(JournalQuotaStore store, Clock clock) {
        return new JournalQuotaManager(
                store,
                JournalQuotaRules.defaultJournalQuotaValidator(),
                clock,
                new ArrayList<>(),
                JournalQuotaEngines.defaultJournalQuotaEngine());
    }
}
