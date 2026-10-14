package com.acme.finance.closeops.journal.agreement;

import java.util.ArrayList;
import java.util.List;

public final class CappedJournalAgreementRules {
    private CappedJournalAgreementRules() {}

    public static CappedJournalAgreementValidator defaultCappedJournalAgreementValidator() {
        return new CappedJournalAgreementValidator(
                new ArrayList<>(List.of(
                        new CappedJournalAgreementGraceDaysRangeRule(255, 255),
                        new CappedJournalAgreementLabelLengthRule(120),
                        new CappedJournalAgreementAllowedOwnerIdRule(new ArrayList<>(List.of("strict", "weighted"))),
                        new CappedJournalAgreementFxRateRangeRule(2.5, 1709.7),
                        new CappedJournalAgreementRequiredSummaryRule("capped journal agreement needs this field"))));
    }
}
