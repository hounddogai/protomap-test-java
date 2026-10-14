package com.acme.finance.credit.collateral.threshold;

import java.util.ArrayList;
import java.util.List;

public final class PendingCollateralThresholdRules {
    private PendingCollateralThresholdRules() {}

    public static PendingCollateralThresholdValidator defaultPendingCollateralThresholdValidator() {
        return new PendingCollateralThresholdValidator(
                new ArrayList<>(List.of(
                        new PendingCollateralThresholdExposureRangeRule(0.8, 928.2),
                        new PendingCollateralThresholdRequiredCodeRule("pending collateral threshold needs this field"),
                        new PendingCollateralThresholdCodePrefixRule("Q"))));
    }
}
