package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;

public final class DefaultJournalPreferenceRules {
    private DefaultJournalPreferenceRules() {}

    public static DefaultJournalPreferenceValidator defaultDefaultJournalPreferenceValidator() {
        return new DefaultJournalPreferenceValidator(
                new ArrayList<>(List.of(
                        new DefaultJournalPreferenceWeightRangeRule(7.5, 2179.2),
                        new DefaultJournalPreferencePriorityRangeRule(120, 255),
                        new DefaultJournalPreferenceCategoryLengthRule(86400))));
    }
}
