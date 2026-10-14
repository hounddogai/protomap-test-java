package com.acme.finance.closeops.journal.agreement;

import java.util.ArrayList;
import java.util.List;

public final class RegionalJournalPolicyRules {
    private RegionalJournalPolicyRules() {}

    public static RegionalJournalPolicyValidator defaultRegionalJournalPolicyValidator() {
        return new RegionalJournalPolicyValidator(
                new ArrayList<>(List.of(
                        new RegionalJournalPolicyWindowDaysRangeRule(80, 120),
                        new RegionalJournalPolicyRequiredInvoiceRefRule("regional journal policy needs a value"),
                        new RegionalJournalPolicyRequiredNameRule("regional journal policy needs an entry"),
                        new RegionalJournalPolicyPriorityRangeRule(16, 120))));
    }
}
