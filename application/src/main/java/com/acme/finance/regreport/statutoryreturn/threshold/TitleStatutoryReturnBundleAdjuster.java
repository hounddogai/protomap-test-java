package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.Map;

public record TitleStatutoryReturnBundleAdjuster(Map<String, Double> factors) implements StatutoryReturnBundleFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(StatutoryReturnBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
