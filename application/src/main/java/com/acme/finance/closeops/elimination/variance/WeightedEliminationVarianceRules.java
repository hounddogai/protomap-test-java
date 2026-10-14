package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public final class WeightedEliminationVarianceRules {
    private WeightedEliminationVarianceRules() {}

    public static WeightedEliminationVarianceValidator defaultWeightedEliminationVarianceValidator() {
        return new WeightedEliminationVarianceValidator(
                new ArrayList<>(List.of(
                        new WeightedEliminationVarianceCeilingRangeRule(8.7, 3887.2),
                        new WeightedEliminationVarianceRequiredLabelRule("weighted elimination variance needs this field"),
                        new WeightedEliminationVarianceFloorValueRangeRule(6.2, 710.5))));
    }
}
