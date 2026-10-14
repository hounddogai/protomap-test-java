package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.Map;

public record LabelManualStatutoryReturnScoreAdjuster(
        Map<String, Double> factors) implements ManualStatutoryReturnScoreModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ManualStatutoryReturnScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
