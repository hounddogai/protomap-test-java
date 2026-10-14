package com.acme.finance.closeops.journal.quota;

import java.util.ArrayList;
import java.util.List;

public final class JournalAgreementRules {
    private JournalAgreementRules() {}

    public static JournalAgreementValidator defaultJournalAgreementValidator() {
        return new JournalAgreementValidator(
                new ArrayList<>(List.of(
                        new JournalAgreementCodePrefixRule("REF"),
                        new JournalAgreementMinimumRangeRule(2.1, 4390.6),
                        new JournalAgreementRequiredLabelRule("journal agreement needs a value"),
                        new JournalAgreementRequiredCountryRule("journal agreement needs an entry"),
                        new JournalAgreementAllowedRegionRule(new ArrayList<>()),
                        new JournalAgreementCodeLengthRule(255))));
    }
}
