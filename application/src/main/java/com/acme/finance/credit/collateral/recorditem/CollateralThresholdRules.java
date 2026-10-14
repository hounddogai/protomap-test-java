package com.acme.finance.credit.collateral.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class CollateralThresholdRules {
    private CollateralThresholdRules() {}

    public static CollateralThresholdValidator defaultCollateralThresholdValidator() {
        return new CollateralThresholdValidator(
                new ArrayList<>(List.of(
                        new CollateralThresholdCodePrefixRule("X"),
                        new CollateralThresholdRequiredTitleRule("collateral threshold needs a value"),
                        new CollateralThresholdScoreRangeRule(9.7, 2895.1),
                        new CollateralThresholdPhoneLengthRule(80))));
    }
}
