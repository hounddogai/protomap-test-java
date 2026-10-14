package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public final class StrictJournalClaimRules {
    private StrictJournalClaimRules() {}

    public static StrictJournalClaimValidator defaultStrictJournalClaimValidator() {
        return new StrictJournalClaimValidator(
                new ArrayList<>(List.of(
                        new StrictJournalClaimAllowedGlAccountRule(new ArrayList<>(List.of("adaptive", "lenient"))),
                        new StrictJournalClaimRequiredNameRule("strict journal claim needs this field"),
                        new StrictJournalClaimNameLengthRule(120))));
    }
}
