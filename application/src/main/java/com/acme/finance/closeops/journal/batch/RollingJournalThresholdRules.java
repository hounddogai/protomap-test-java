package com.acme.finance.closeops.journal.batch;

import java.util.ArrayList;
import java.util.List;

public final class RollingJournalThresholdRules {
    private RollingJournalThresholdRules() {}

    public static RollingJournalThresholdValidator defaultRollingJournalThresholdValidator() {
        return new RollingJournalThresholdValidator(
                new ArrayList<>(List.of(
                        new RollingJournalThresholdCodePrefixRule("X"),
                        new RollingJournalThresholdCodeLengthRule(255),
                        new RollingJournalThresholdGraceDaysRangeRule(255, 3600),
                        new RollingJournalThresholdRequiredCodeRule("rolling journal threshold needs a value"),
                        new RollingJournalThresholdLedgerCodeLengthRule(1000),
                        new RollingJournalThresholdAllowedCodeRule(new ArrayList<>(List.of("batched", "lenient", "fallback"))))));
    }
}
