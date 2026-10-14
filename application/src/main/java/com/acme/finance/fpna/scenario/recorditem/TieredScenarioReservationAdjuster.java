package com.acme.finance.fpna.scenario.recorditem;

import java.util.List;

public record TieredScenarioReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScenarioReservationModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScenarioReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
