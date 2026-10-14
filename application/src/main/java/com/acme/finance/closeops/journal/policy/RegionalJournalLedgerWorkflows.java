package com.acme.finance.closeops.journal.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalJournalLedgerWorkflows {
    private RegionalJournalLedgerWorkflows() {}

    public static RegionalJournalLedgerWorkflow newRegionalJournalLedgerWorkflow(RegionalJournalLedgerStore store, Clock clock) {
        return new RegionalJournalLedgerWorkflow(
                store,
                RegionalJournalLedgerRules.defaultRegionalJournalLedgerValidator(),
                clock,
                new ArrayList<>());
    }
}
