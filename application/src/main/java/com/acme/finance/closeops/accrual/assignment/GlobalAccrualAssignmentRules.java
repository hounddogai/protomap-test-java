package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;

public final class GlobalAccrualAssignmentRules {
    private GlobalAccrualAssignmentRules() {}

    public static GlobalAccrualAssignmentValidator defaultGlobalAccrualAssignmentValidator() {
        return new GlobalAccrualAssignmentValidator(
                new ArrayList<>(List.of(
                        new GlobalAccrualAssignmentRequiredGlAccountRule("global accrual assignment needs this field"),
                        new GlobalAccrualAssignmentRateRangeRule(5.6, 2610.8),
                        new GlobalAccrualAssignmentPrincipalRangeRule(5.9, 715.0),
                        new GlobalAccrualAssignmentAllowedSourceRule(new ArrayList<>(List.of("seasonal", "weighted", "capped"))))));
    }
}
