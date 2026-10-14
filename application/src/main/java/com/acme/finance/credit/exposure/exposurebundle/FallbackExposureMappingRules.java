package com.acme.finance.credit.exposure.exposurebundle;

import java.util.ArrayList;
import java.util.List;

public final class FallbackExposureMappingRules {
    private FallbackExposureMappingRules() {}

    public static FallbackExposureMappingValidator defaultFallbackExposureMappingValidator() {
        return new FallbackExposureMappingValidator(
                new ArrayList<>(List.of(
                        new FallbackExposureMappingMarginRangeRule(0.9, 3087.4),
                        new FallbackExposureMappingCodeLengthRule(64),
                        new FallbackExposureMappingTaxRateRangeRule(3.9, 2911.1),
                        new FallbackExposureMappingNameLengthRule(64),
                        new FallbackExposureMappingRequiredNameRule("fallback exposure mapping needs a value"),
                        new FallbackExposureMappingRequiredLabelRule("fallback exposure mapping needs an entry"))));
    }
}
