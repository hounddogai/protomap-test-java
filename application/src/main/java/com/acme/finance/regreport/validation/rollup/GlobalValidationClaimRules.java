package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public final class GlobalValidationClaimRules {
    private GlobalValidationClaimRules() {}

    public static GlobalValidationClaimValidator defaultGlobalValidationClaimValidator() {
        return new GlobalValidationClaimValidator(
                new ArrayList<>(List.of(
                        new GlobalValidationClaimCodeLengthRule(80),
                        new GlobalValidationClaimRevisionRangeRule(255, 3600),
                        new GlobalValidationClaimRequiredOwnerIdRule("global validation claim needs a value"),
                        new GlobalValidationClaimRequiredLabelRule("global validation claim needs a value"),
                        new GlobalValidationClaimPinnedGuardRule(120),
                        new GlobalValidationClaimReviewerLengthRule(32))));
    }
}
