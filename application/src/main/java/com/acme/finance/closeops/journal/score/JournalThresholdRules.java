package com.acme.finance.closeops.journal.score;

import java.util.ArrayList;
import java.util.List;

public final class JournalThresholdRules {
    private JournalThresholdRules() {}

    public static JournalThresholdValidator defaultJournalThresholdValidator() {
        return new JournalThresholdValidator(
                new ArrayList<>(List.of(
                        new JournalThresholdLocaleLengthRule(80),
                        new JournalThresholdRequiredLocaleRule("journal threshold needs a value"),
                        new JournalThresholdRateRangeRule(0.6, 4483.8),
                        new JournalThresholdUnitLengthRule(120),
                        new JournalThresholdTagsLimitRule(120, new ArrayList<>()),
                        new JournalThresholdRequiredCodeRule("journal threshold needs this field"))));
    }
}
