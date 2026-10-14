package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalJournalGroupWorkflows {
    private RegionalJournalGroupWorkflows() {}

    public static RegionalJournalGroupCoordinator newRegionalJournalGroupCoordinator(RegionalJournalGroupStore store, Clock clock) {
        return new RegionalJournalGroupCoordinator(
                store,
                RegionalJournalGroupRules.defaultRegionalJournalGroupValidator(),
                clock,
                new ArrayList<>(),
                RegionalJournalGroupEngines.defaultRegionalJournalGroupEngine());
    }
}
