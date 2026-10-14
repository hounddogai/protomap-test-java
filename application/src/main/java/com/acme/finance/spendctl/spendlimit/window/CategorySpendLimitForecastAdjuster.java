package com.acme.finance.spendctl.spendlimit.window;

import java.util.Map;

public record CategorySpendLimitForecastAdjuster(Map<String, Double> factors) implements SpendLimitForecastStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(SpendLimitForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
