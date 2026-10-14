package com.acme.finance.closeops.periodclose.rollup;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseRollupRules {
    private PeriodCloseRollupRules() {}

    public static PeriodCloseRollupValidator defaultPeriodCloseRollupValidator() {
        return new PeriodCloseRollupValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseRollupInvoiceRefLengthRule(64),
                        new PeriodCloseRollupRequiredInvoiceRefRule("period close rollup needs an entry"),
                        new PeriodCloseRollupMaximumRangeRule(2.5, 2524.5))));
    }
}
