package com.acme.finance.closeops.journal.threshold;

import java.util.ArrayList;
import java.util.List;

public final class PendingJournalBaselineRules {
    private PendingJournalBaselineRules() {}

    public static PendingJournalBaselineValidator defaultPendingJournalBaselineValidator() {
        return new PendingJournalBaselineValidator(
                new ArrayList<>(List.of(
                        new PendingJournalBaselineRequiredGlAccountRule("pending journal baseline needs an entry"),
                        new PendingJournalBaselineApprovalLimitRangeRule(4.0, 2813.7),
                        new PendingJournalBaselineEntityCodeLengthRule(120),
                        new PendingJournalBaselineAllowedTitleRule(new ArrayList<>()))));
    }
}
