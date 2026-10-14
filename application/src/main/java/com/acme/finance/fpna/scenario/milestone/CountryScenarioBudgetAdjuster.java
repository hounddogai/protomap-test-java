package com.acme.finance.fpna.scenario.milestone;

import java.util.Map;

public record CountryScenarioBudgetAdjuster(Map<String, Double> factors) implements ScenarioBudgetFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ScenarioBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
