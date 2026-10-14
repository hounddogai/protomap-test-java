package com.acme.finance.closeops.periodclose.summary;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseSummaryRules {
    private PeriodCloseSummaryRules() {}

    public static PeriodCloseSummaryValidator defaultPeriodCloseSummaryValidator() {
        return new PeriodCloseSummaryValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseSummaryOwnerIdLengthRule(32),
                        new PeriodCloseSummaryCodeLengthRule(32),
                        new PeriodCloseSummaryRequiredOwnerIdRule("period close summary needs a value"),
                        new PeriodCloseSummaryRequiredExternalRefRule("period close summary needs an entry"))));
    }
}
