package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledValidationClaimRules {
    private ScheduledValidationClaimRules() {}

    public static ScheduledValidationClaimValidator defaultScheduledValidationClaimValidator() {
        return new ScheduledValidationClaimValidator(
                new ArrayList<>(List.of(
                        new ScheduledValidationClaimExternalRefLengthRule(32),
                        new ScheduledValidationClaimCodeLengthRule(32),
                        new ScheduledValidationClaimCodePrefixRule("REF"),
                        new ScheduledValidationClaimWeightRangeRule(3.0, 693.3))));
    }
}
