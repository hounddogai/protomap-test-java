package com.acme.finance.closeops.accrual.policy;

import java.util.ArrayList;
import java.util.List;

public final class AccrualMappingRules {
    private AccrualMappingRules() {}

    public static AccrualMappingValidator defaultAccrualMappingValidator() {
        return new AccrualMappingValidator(
                new ArrayList<>(List.of(
                        new AccrualMappingActiveGuardRule(4.9),
                        new AccrualMappingRequiredReviewerRule("accrual mapping needs this field"),
                        new AccrualMappingEntityCodeLengthRule(1000),
                        new AccrualMappingRequiredCodeRule("accrual mapping needs a value"))));
    }
}
