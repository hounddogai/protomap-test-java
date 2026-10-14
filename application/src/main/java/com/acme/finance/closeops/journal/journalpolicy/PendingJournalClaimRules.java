package com.acme.finance.closeops.journal.journalpolicy;

import java.util.ArrayList;
import java.util.List;

public final class PendingJournalClaimRules {
    private PendingJournalClaimRules() {}

    public static PendingJournalClaimValidator defaultPendingJournalClaimValidator() {
        return new PendingJournalClaimValidator(
                new ArrayList<>(List.of(
                        new PendingJournalClaimTitleLengthRule(86400),
                        new PendingJournalClaimCodeLengthRule(3600),
                        new PendingJournalClaimCodePrefixRule("ACM"),
                        new PendingJournalClaimRequiredTitleRule("pending journal claim needs a value"),
                        new PendingJournalClaimEndsAtRangeRule(32, 64))));
    }
}
