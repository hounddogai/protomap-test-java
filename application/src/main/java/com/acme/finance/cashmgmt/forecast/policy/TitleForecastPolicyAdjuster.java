package com.acme.finance.cashmgmt.forecast.policy;

import java.util.Map;

public record TitleForecastPolicyAdjuster(Map<String, Double> factors) implements ForecastPolicyModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ForecastPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
