package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.Map;

public record LocaleSeasonalStatutoryReturnGroupAdjuster(
        Map<String, Double> factors) implements SeasonalStatutoryReturnGroupFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(SeasonalStatutoryReturnGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
