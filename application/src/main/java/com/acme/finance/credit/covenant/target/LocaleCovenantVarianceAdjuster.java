package com.acme.finance.credit.covenant.target;

import java.util.Map;

public record LocaleCovenantVarianceAdjuster(Map<String, Double> factors) implements CovenantVarianceFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(CovenantVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
