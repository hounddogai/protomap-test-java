package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public final class GlobalJournalAllocationRules {
    private GlobalJournalAllocationRules() {}

    public static GlobalJournalAllocationValidator defaultGlobalJournalAllocationValidator() {
        return new GlobalJournalAllocationValidator(
                new ArrayList<>(List.of(
                        new GlobalJournalAllocationRequiredCodeRule("global journal allocation needs an entry"),
                        new GlobalJournalAllocationCodeLengthRule(16),
                        new GlobalJournalAllocationTenorDaysRangeRule(64, 64),
                        new GlobalJournalAllocationRequiredEntityCodeRule("global journal allocation needs an entry"))));
    }
}
