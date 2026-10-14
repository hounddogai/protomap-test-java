package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public final class WeightedConsolidationEstimateRules {
    private WeightedConsolidationEstimateRules() {}

    public static WeightedConsolidationEstimateValidator defaultWeightedConsolidationEstimateValidator() {
        return new WeightedConsolidationEstimateValidator(
                new ArrayList<>(List.of(
                        new WeightedConsolidationEstimateCodeLengthRule(32),
                        new WeightedConsolidationEstimateRequiredCodeRule("weighted consolidation estimate needs an entry"),
                        new WeightedConsolidationEstimateVisibleGuardRule(86400))));
    }
}
