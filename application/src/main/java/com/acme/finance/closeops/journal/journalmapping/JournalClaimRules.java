package com.acme.finance.closeops.journal.journalmapping;

import java.util.ArrayList;
import java.util.List;

public final class JournalClaimRules {
    private JournalClaimRules() {}

    public static JournalClaimValidator defaultJournalClaimValidator() {
        return new JournalClaimValidator(
                new ArrayList<>(List.of(
                        new JournalClaimContactEmailLengthRule(86400),
                        new JournalClaimAllowedLabelRule(new ArrayList<>(List.of("fallback"))),
                        new JournalClaimRequiredReviewerRule("journal claim needs an entry"))));
    }
}
