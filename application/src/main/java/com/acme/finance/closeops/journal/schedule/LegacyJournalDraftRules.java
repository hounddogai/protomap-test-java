package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;

public final class LegacyJournalDraftRules {
    private LegacyJournalDraftRules() {}

    public static LegacyJournalDraftValidator defaultLegacyJournalDraftValidator() {
        return new LegacyJournalDraftValidator(
                new ArrayList<>(List.of(
                        new LegacyJournalDraftRequiredCodeRule("legacy journal draft needs an entry"),
                        new LegacyJournalDraftCapacityRangeRule(120, 255),
                        new LegacyJournalDraftRequiredNameRule("legacy journal draft needs an entry"))));
    }
}
