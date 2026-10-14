package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;

public final class ManualPeriodCloseClaimRules {
    private ManualPeriodCloseClaimRules() {}

    public static ManualPeriodCloseClaimValidator defaultManualPeriodCloseClaimValidator() {
        return new ManualPeriodCloseClaimValidator(
                new ArrayList<>(List.of(
                        new ManualPeriodCloseClaimWindowDaysRangeRule(255, 3600),
                        new ManualPeriodCloseClaimRequiredCostCenterRule("manual period close claim needs a value"),
                        new ManualPeriodCloseClaimCodeLengthRule(1000),
                        new ManualPeriodCloseClaimCeilingRangeRule(3.6, 2944.0),
                        new ManualPeriodCloseClaimEntityCodeLengthRule(3600))));
    }
}
