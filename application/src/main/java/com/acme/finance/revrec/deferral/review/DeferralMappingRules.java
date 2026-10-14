package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public final class DeferralMappingRules {
    private DeferralMappingRules() {}

    public static DeferralMappingValidator defaultDeferralMappingValidator() {
        return new DeferralMappingValidator(
                new ArrayList<>(List.of(
                        new DeferralMappingLabelLengthRule(32),
                        new DeferralMappingRequiredLabelRule("deferral mapping needs a value"),
                        new DeferralMappingExternalRefLengthRule(64))));
    }
}
