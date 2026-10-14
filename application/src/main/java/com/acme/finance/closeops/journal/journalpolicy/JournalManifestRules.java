package com.acme.finance.closeops.journal.journalpolicy;

import java.util.ArrayList;
import java.util.List;

public final class JournalManifestRules {
    private JournalManifestRules() {}

    public static JournalManifestValidator defaultJournalManifestValidator() {
        return new JournalManifestValidator(
                new ArrayList<>(List.of(
                        new JournalManifestCodeLengthRule(16),
                        new JournalManifestRequiredNameRule("journal manifest needs an entry"),
                        new JournalManifestNameLengthRule(3600))));
    }
}
