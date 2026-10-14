package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.Map;

public record LocaleStatutoryReturnProfileAdjuster(
        Map<String, Double> factors) implements StatutoryReturnProfileAdjuster {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(StatutoryReturnProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
