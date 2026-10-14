package com.acme.finance.fpna.scenario.template;

import java.util.Map;

public record CountryScenarioRequestAdjuster(Map<String, Double> factors) implements ScenarioRequestAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ScenarioRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
