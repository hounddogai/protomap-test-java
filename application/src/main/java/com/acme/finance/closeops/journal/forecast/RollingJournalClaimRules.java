package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public final class RollingJournalClaimRules {
    private RollingJournalClaimRules() {}

    public static RollingJournalClaimValidator defaultRollingJournalClaimValidator() {
        return new RollingJournalClaimValidator(
                new ArrayList<>(List.of(
                        new RollingJournalClaimNotesLengthRule(80),
                        new RollingJournalClaimCodePrefixRule("REF"),
                        new RollingJournalClaimBudgetRangeRule(6.4, 4434.1),
                        new RollingJournalClaimTitleLengthRule(86400),
                        new RollingJournalClaimAllowedCodeRule(new ArrayList<>(List.of("regional"))))));
    }
}
