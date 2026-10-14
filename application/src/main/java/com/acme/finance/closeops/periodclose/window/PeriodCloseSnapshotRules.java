package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseSnapshotRules {
    private PeriodCloseSnapshotRules() {}

    public static PeriodCloseSnapshotValidator defaultPeriodCloseSnapshotValidator() {
        return new PeriodCloseSnapshotValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseSnapshotRequiredCodeRule("period close snapshot needs this field"),
                        new PeriodCloseSnapshotCodeLengthRule(86400),
                        new PeriodCloseSnapshotTenorDaysRangeRule(32, 80),
                        new PeriodCloseSnapshotRequiredCurrencyRule("period close snapshot needs a value"),
                        new PeriodCloseSnapshotCapacityRangeRule(64, 3600))));
    }
}
