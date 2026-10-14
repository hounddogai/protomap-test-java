package com.acme.finance.regreport.statutoryreturn.score;

import java.util.Map;

public record LabelPrimaryStatutoryReturnVarianceAdjuster(
        Map<String, Double> factors) implements PrimaryStatutoryReturnVarianceStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PrimaryStatutoryReturnVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
