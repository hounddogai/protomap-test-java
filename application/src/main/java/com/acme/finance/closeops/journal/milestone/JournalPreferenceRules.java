package com.acme.finance.closeops.journal.milestone;

import java.util.ArrayList;
import java.util.List;

public final class JournalPreferenceRules {
    private JournalPreferenceRules() {}

    public static JournalPreferenceValidator defaultJournalPreferenceValidator() {
        return new JournalPreferenceValidator(
                new ArrayList<>(List.of(
                        new JournalPreferenceRequiredLabelRule("journal preference needs a value"),
                        new JournalPreferenceRegionLengthRule(120),
                        new JournalPreferenceAllowedCodeRule(new ArrayList<>()),
                        new JournalPreferenceLabelLengthRule(86400),
                        new JournalPreferenceRequiredCodeRule("journal preference needs this field"))));
    }
}
