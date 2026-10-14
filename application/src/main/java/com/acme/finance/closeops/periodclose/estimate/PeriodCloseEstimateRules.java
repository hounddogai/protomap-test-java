package com.acme.finance.closeops.periodclose.estimate;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseEstimateRules {
    private PeriodCloseEstimateRules() {}

    public static PeriodCloseEstimateValidator defaultPeriodCloseEstimateValidator() {
        return new PeriodCloseEstimateValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseEstimateRequiredLedgerCodeRule("period close estimate needs a value"),
                        new PeriodCloseEstimateRequiredOwnerIdRule("period close estimate needs an entry"),
                        new PeriodCloseEstimateCodeLengthRule(1000),
                        new PeriodCloseEstimateDurationMinutesRangeRule(64, 64))));
    }
}
