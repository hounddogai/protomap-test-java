package com.acme.finance.credit.collateral.manifest;

import java.util.ArrayList;
import java.util.List;

public final class CollateralVarianceRules {
    private CollateralVarianceRules() {}

    public static CollateralVarianceValidator defaultCollateralVarianceValidator() {
        return new CollateralVarianceValidator(
                new ArrayList<>(List.of(
                        new CollateralVarianceLabelLengthRule(1000),
                        new CollateralVarianceThresholdRangeRule(3.4, 2154.0),
                        new CollateralVarianceCeilingRangeRule(9.3, 2506.3),
                        new CollateralVarianceRequiredCodeRule("collateral variance needs this field"),
                        new CollateralVarianceBatchSizeRangeRule(120, 86400),
                        new CollateralVarianceRequiredLabelRule("collateral variance needs a value"))));
    }
}
