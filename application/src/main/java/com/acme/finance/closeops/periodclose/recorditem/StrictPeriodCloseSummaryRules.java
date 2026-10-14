package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class StrictPeriodCloseSummaryRules {
    private StrictPeriodCloseSummaryRules() {}

    public static StrictPeriodCloseSummaryValidator defaultStrictPeriodCloseSummaryValidator() {
        return new StrictPeriodCloseSummaryValidator(
                new ArrayList<>(List.of(
                        new StrictPeriodCloseSummaryAllowedContactEmailRule(new ArrayList<>(List.of("capped"))),
                        new StrictPeriodCloseSummaryRequiredTitleRule("strict period close summary needs an entry"),
                        new StrictPeriodCloseSummaryContactEmailLengthRule(86400))));
    }
}
