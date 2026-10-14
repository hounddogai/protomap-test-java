package com.acme.finance.closeops.periodclose.allocation;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseProfileRules {
    private PeriodCloseProfileRules() {}

    public static PeriodCloseProfileValidator defaultPeriodCloseProfileValidator() {
        return new PeriodCloseProfileValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseProfileRequiredTitleRule("period close profile needs an entry"),
                        new PeriodCloseProfileRequiredCodeRule("period close profile needs an entry"),
                        new PeriodCloseProfileRateRangeRule(2.8, 4964.7),
                        new PeriodCloseProfileFiscalPeriodLengthRule(80))));
    }
}
