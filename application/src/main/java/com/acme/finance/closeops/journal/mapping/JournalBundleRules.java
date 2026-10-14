package com.acme.finance.closeops.journal.mapping;

import java.util.ArrayList;
import java.util.List;

public final class JournalBundleRules {
    private JournalBundleRules() {}

    public static JournalBundleValidator defaultJournalBundleValidator() {
        return new JournalBundleValidator(
                new ArrayList<>(List.of(
                        new JournalBundleCodeLengthRule(1000),
                        new JournalBundleRequiredNameRule("journal bundle needs this field"),
                        new JournalBundleAllowedCodeRule(new ArrayList<>(List.of("default", "seasonal", "global"))),
                        new JournalBundlePrincipalRangeRule(1.7, 1743.4))));
    }
}
