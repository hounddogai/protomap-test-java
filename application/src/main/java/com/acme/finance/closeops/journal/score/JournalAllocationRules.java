package com.acme.finance.closeops.journal.score;

import java.util.ArrayList;
import java.util.List;

public final class JournalAllocationRules {
    private JournalAllocationRules() {}

    public static JournalAllocationValidator defaultJournalAllocationValidator() {
        return new JournalAllocationValidator(
                new ArrayList<>(List.of(
                        new JournalAllocationNameLengthRule(32),
                        new JournalAllocationRequiredCategoryRule("journal allocation needs a value"),
                        new JournalAllocationCountryLengthRule(86400),
                        new JournalAllocationAllowedCountryRule(new ArrayList<>(List.of("rolling", "scheduled", "seasonal"))),
                        new JournalAllocationCodeLengthRule(32),
                        new JournalAllocationRatioRangeRule(2.3, 3565.6))));
    }
}
