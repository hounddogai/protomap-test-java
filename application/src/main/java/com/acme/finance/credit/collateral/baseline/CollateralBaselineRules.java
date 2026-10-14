package com.acme.finance.credit.collateral.baseline;

import java.util.ArrayList;
import java.util.List;

public final class CollateralBaselineRules {
    private CollateralBaselineRules() {}

    public static CollateralBaselineValidator defaultCollateralBaselineValidator() {
        return new CollateralBaselineValidator(
                new ArrayList<>(List.of(
                        new CollateralBaselineLabelLengthRule(16),
                        new CollateralBaselineCodePrefixRule("ACM"),
                        new CollateralBaselineRequiredLabelRule("collateral baseline needs this field"),
                        new CollateralBaselineExternalRefLengthRule(80),
                        new CollateralBaselineRequiredCodeRule("collateral baseline needs this field"))));
    }
}
