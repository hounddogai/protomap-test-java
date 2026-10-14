package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyJournalDraftWorkflows {
    private LegacyJournalDraftWorkflows() {}

    public static LegacyJournalDraftService newLegacyJournalDraftService(LegacyJournalDraftStore store, Clock clock) {
        return new LegacyJournalDraftService(
                store,
                LegacyJournalDraftRules.defaultLegacyJournalDraftValidator(),
                clock,
                new ArrayList<>(),
                LegacyJournalDraftEngines.defaultLegacyJournalDraftEngine());
    }
}
