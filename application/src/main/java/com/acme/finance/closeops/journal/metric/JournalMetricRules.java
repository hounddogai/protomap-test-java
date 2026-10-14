package com.acme.finance.closeops.journal.metric;

import java.util.ArrayList;
import java.util.List;

public final class JournalMetricRules {
    private JournalMetricRules() {}

    public static JournalMetricValidator defaultJournalMetricValidator() {
        return new JournalMetricValidator(
                new ArrayList<>(List.of(
                        new JournalMetricSourceLengthRule(16),
                        new JournalMetricCodePrefixRule("Q"),
                        new JournalMetricRequiredSourceRule("journal metric needs this field"))));
    }
}
