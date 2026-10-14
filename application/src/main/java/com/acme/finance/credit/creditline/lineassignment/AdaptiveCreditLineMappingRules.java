package com.acme.finance.credit.creditline.lineassignment;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveCreditLineMappingRules {
    private AdaptiveCreditLineMappingRules() {}

    public static AdaptiveCreditLineMappingValidator defaultAdaptiveCreditLineMappingValidator() {
        return new AdaptiveCreditLineMappingValidator(
                new ArrayList<>(List.of(
                        new AdaptiveCreditLineMappingAllowedCodeRule(
                                new ArrayList<>(List.of("seasonal", "weighted", "seasonal"))),
                        new AdaptiveCreditLineMappingRequiredCodeRule("adaptive credit line mapping needs an entry"),
                        new AdaptiveCreditLineMappingCodeLengthRule(120))));
    }
}
