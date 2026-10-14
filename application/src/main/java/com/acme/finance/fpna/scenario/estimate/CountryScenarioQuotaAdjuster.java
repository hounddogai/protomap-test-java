package com.acme.finance.fpna.scenario.estimate;

import java.util.Map;

public record CountryScenarioQuotaAdjuster(Map<String, Double> factors) implements ScenarioQuotaModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ScenarioQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
