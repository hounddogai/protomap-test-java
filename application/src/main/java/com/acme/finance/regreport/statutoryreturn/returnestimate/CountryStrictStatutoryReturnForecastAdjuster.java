package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.Map;

public record CountryStrictStatutoryReturnForecastAdjuster(
        Map<String, Double> factors) implements StrictStatutoryReturnForecastStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(StrictStatutoryReturnForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
