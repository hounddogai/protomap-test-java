package com.acme.finance.taxops.withholding.checkpoint;

import java.util.Map;

public record LabelWithholdingScoreAdjuster(Map<String, Double> factors) implements WithholdingScoreStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(WithholdingScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
