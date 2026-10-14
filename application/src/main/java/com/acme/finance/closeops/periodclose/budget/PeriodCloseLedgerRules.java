package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseLedgerRules {
    private PeriodCloseLedgerRules() {}

    public static PeriodCloseLedgerValidator defaultPeriodCloseLedgerValidator() {
        return new PeriodCloseLedgerValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseLedgerRequiredCodeRule("period close ledger needs an entry"),
                        new PeriodCloseLedgerRequiredTimezoneRule("period close ledger needs an entry"),
                        new PeriodCloseLedgerAllowedTimezoneRule(new ArrayList<>()),
                        new PeriodCloseLedgerRatioRangeRule(6.8, 2377.8))));
    }
}
