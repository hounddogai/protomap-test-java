package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public final class JournalBaselineRules {
    private JournalBaselineRules() {}

    public static JournalBaselineValidator defaultJournalBaselineValidator() {
        return new JournalBaselineValidator(
                new ArrayList<>(List.of(
                        new JournalBaselineRequiredCodeRule("journal baseline needs a value"),
                        new JournalBaselineChecksumLengthRule(3600),
                        new JournalBaselineRequiredLabelRule("journal baseline needs an entry"),
                        new JournalBaselineAllowedCodeRule(new ArrayList<>(List.of("batched"))))));
    }
}
