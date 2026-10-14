package com.acme.finance.fpna.scenario.recorditem;

import java.util.Map;

public record CountryScenarioReservationAdjuster(Map<String, Double> factors) implements ScenarioReservationModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ScenarioReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
