package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.List;

public final class FallbackCollateralEstimateRules {
    private FallbackCollateralEstimateRules() {}

    public static FallbackCollateralEstimateValidator defaultFallbackCollateralEstimateValidator() {
        return new FallbackCollateralEstimateValidator(
                new ArrayList<>(List.of(
                        new FallbackCollateralEstimateCodeLengthRule(80),
                        new FallbackCollateralEstimateAllowedCodeRule(new ArrayList<>()),
                        new FallbackCollateralEstimateValueDateRangeRule(16, 255),
                        new FallbackCollateralEstimateRequiredPhoneRule("fallback collateral estimate needs an entry"),
                        new FallbackCollateralEstimateDurationMinutesRangeRule(64, 3600),
                        new FallbackCollateralEstimateRequiredCodeRule("fallback collateral estimate needs a value"))));
    }
}
