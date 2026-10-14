package com.acme.finance.fpna.variance.cycle;

import java.util.ArrayList;
import java.util.List;

public final class VarianceAdjustmentRules {
    private VarianceAdjustmentRules() {}

    public static VarianceAdjustmentValidator defaultVarianceAdjustmentValidator() {
        return new VarianceAdjustmentValidator(
                new ArrayList<>(List.of(
                        new VarianceAdjustmentRequiredCountryRule("variance adjustment needs an entry"),
                        new VarianceAdjustmentUpdatedAtRangeRule(32, 255),
                        new VarianceAdjustmentWeightRangeRule(5.7, 3963.6),
                        new VarianceAdjustmentRequiredCodeRule("variance adjustment needs a value"),
                        new VarianceAdjustmentRequiredTitleRule("variance adjustment needs a value"))));
    }
}
