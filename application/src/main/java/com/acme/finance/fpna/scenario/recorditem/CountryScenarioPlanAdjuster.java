package com.acme.finance.fpna.scenario.recorditem;

import java.util.Map;

public record CountryScenarioPlanAdjuster(Map<String, Double> factors) implements ScenarioPlanAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ScenarioPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
