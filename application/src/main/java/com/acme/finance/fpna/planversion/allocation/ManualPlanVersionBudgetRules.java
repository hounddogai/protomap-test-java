package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ManualPlanVersionBudgetRules {
    private ManualPlanVersionBudgetRules() {}

    public static ManualPlanVersionBudgetValidator defaultManualPlanVersionBudgetValidator() {
        return new ManualPlanVersionBudgetValidator(
                new ArrayList<>(List.of(
                        new ManualPlanVersionBudgetEntityCodeLengthRule(64),
                        new ManualPlanVersionBudgetAllowedRegionRule(new ArrayList<>(List.of("regional"))),
                        new ManualPlanVersionBudgetRegionLengthRule(80),
                        new ManualPlanVersionBudgetCodeLengthRule(1000))));
    }
}
