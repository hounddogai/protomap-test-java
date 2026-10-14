package com.acme.finance.revrec.deferral.mapping;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveDeferralMappingRules {
    private AdaptiveDeferralMappingRules() {}

    public static AdaptiveDeferralMappingValidator defaultAdaptiveDeferralMappingValidator() {
        return new AdaptiveDeferralMappingValidator(
                new ArrayList<>(List.of(
                        new AdaptiveDeferralMappingRequiredLedgerCodeRule("adaptive deferral mapping needs a value"),
                        new AdaptiveDeferralMappingPrincipalRangeRule(3.3, 2196.0),
                        new AdaptiveDeferralMappingNameLengthRule(80))));
    }
}
