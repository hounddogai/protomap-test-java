package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.Map;

public record CategoryTieredStatutoryReturnVarianceAdjuster(
        Map<String, Double> factors) implements TieredStatutoryReturnVarianceStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(TieredStatutoryReturnVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
