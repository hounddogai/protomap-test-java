package com.acme.finance.closeops.journal.quota;

import java.util.ArrayList;
import java.util.List;

public final class JournalQuotaRules {
    private JournalQuotaRules() {}

    public static JournalQuotaValidator defaultJournalQuotaValidator() {
        return new JournalQuotaValidator(
                new ArrayList<>(List.of(
                        new JournalQuotaFiscalPeriodLengthRule(1000),
                        new JournalQuotaCodePrefixRule("OPS"),
                        new JournalQuotaRequiredCategoryRule("journal quota needs a value"),
                        new JournalQuotaCodeLengthRule(120))));
    }
}
