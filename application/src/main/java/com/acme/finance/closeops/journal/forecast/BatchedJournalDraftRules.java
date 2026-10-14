package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public final class BatchedJournalDraftRules {
    private BatchedJournalDraftRules() {}

    public static BatchedJournalDraftValidator defaultBatchedJournalDraftValidator() {
        return new BatchedJournalDraftValidator(
                new ArrayList<>(List.of(
                        new BatchedJournalDraftCodeLengthRule(16),
                        new BatchedJournalDraftRequiredLocaleRule("batched journal draft needs this field"),
                        new BatchedJournalDraftAllowedNameRule(new ArrayList<>(List.of("pending", "adaptive", "legacy"))))));
    }
}
