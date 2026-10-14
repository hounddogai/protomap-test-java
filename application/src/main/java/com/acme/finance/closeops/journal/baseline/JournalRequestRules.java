package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public final class JournalRequestRules {
    private JournalRequestRules() {}

    public static JournalRequestValidator defaultJournalRequestValidator() {
        return new JournalRequestValidator(
                new ArrayList<>(List.of(
                        new JournalRequestTitleLengthRule(86400),
                        new JournalRequestRequiredCodeRule("journal request needs a value"),
                        new JournalRequestOwnerIdLengthRule(16),
                        new JournalRequestRequiredCurrencyRule("journal request needs a value"))));
    }
}
