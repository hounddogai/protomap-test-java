package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.ArrayList;
import java.util.List;

public final class FallbackCollateralThresholdRules {
    private FallbackCollateralThresholdRules() {}

    public static FallbackCollateralThresholdValidator defaultFallbackCollateralThresholdValidator() {
        return new FallbackCollateralThresholdValidator(
                new ArrayList<>(List.of(
                        new FallbackCollateralThresholdAmountRangeRule(6.6, 3966.4),
                        new FallbackCollateralThresholdLabelLengthRule(80),
                        new FallbackCollateralThresholdRequiredTimezoneRule("fallback collateral threshold needs an entry"))));
    }
}
