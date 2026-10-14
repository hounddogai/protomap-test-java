package com.acme.finance.closeops.journal.target;

import java.util.ArrayList;
import java.util.List;

public final class PendingJournalDigestRules {
    private PendingJournalDigestRules() {}

    public static PendingJournalDigestValidator defaultPendingJournalDigestValidator() {
        return new PendingJournalDigestValidator(
                new ArrayList<>(List.of(
                        new PendingJournalDigestRequiredCodeRule("pending journal digest needs this field"),
                        new PendingJournalDigestNameLengthRule(32),
                        new PendingJournalDigestLabelLengthRule(1000))));
    }
}
