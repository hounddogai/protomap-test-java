package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanSnapshotRules {
    private HeadcountPlanSnapshotRules() {}

    public static HeadcountPlanSnapshotValidator defaultHeadcountPlanSnapshotValidator() {
        return new HeadcountPlanSnapshotValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanSnapshotBudgetRangeRule(3.6, 1965.7),
                        new HeadcountPlanSnapshotStartsAtRangeRule(80, 120),
                        new HeadcountPlanSnapshotAllowedFiscalPeriodRule(new ArrayList<>(List.of("seasonal", "weighted"))),
                        new HeadcountPlanSnapshotRequiredLocaleRule("headcount plan snapshot needs an entry"),
                        new HeadcountPlanSnapshotCodePrefixRule("X"),
                        new HeadcountPlanSnapshotLabelLengthRule(120))));
    }
}
