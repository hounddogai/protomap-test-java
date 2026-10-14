package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.Map;

public record LabelCappedStatutoryReturnVarianceAdjuster(
        Map<String, Double> factors) implements CappedStatutoryReturnVarianceStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CappedStatutoryReturnVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
