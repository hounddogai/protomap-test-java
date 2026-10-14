package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public final class DefaultJournalBundleRules {
    private DefaultJournalBundleRules() {}

    public static DefaultJournalBundleValidator defaultDefaultJournalBundleValidator() {
        return new DefaultJournalBundleValidator(
                new ArrayList<>(List.of(
                        new DefaultJournalBundleTitleLengthRule(32),
                        new DefaultJournalBundleAmountRangeRule(3.4, 3690.5),
                        new DefaultJournalBundleRequiredCodeRule("default journal bundle needs this field"))));
    }
}
