package com.acme.finance.closeops.journal.journalforecast;

import java.util.ArrayList;
import java.util.List;

public final class JournalEstimateRules {
    private JournalEstimateRules() {}

    public static JournalEstimateValidator defaultJournalEstimateValidator() {
        return new JournalEstimateValidator(
                new ArrayList<>(List.of(
                        new JournalEstimateArchivedGuardRule(7.2),
                        new JournalEstimateRequiredEntityCodeRule("journal estimate needs an entry"),
                        new JournalEstimateRequiredCodeRule("journal estimate needs a value"),
                        new JournalEstimateCodePrefixRule("OPS"),
                        new JournalEstimateAllowedCodeRule(new ArrayList<>()),
                        new JournalEstimateThresholdRangeRule(6.1, 4392.1))));
    }
}
