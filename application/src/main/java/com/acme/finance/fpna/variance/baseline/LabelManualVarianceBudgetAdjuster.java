package com.acme.finance.fpna.variance.baseline;

import java.util.Map;

public record LabelManualVarianceBudgetAdjuster(Map<String, Double> factors) implements ManualVarianceBudgetFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ManualVarianceBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
