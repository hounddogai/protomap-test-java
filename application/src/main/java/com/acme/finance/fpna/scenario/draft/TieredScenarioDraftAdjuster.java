package com.acme.finance.fpna.scenario.draft;

import java.util.List;

public record TieredScenarioDraftAdjuster(List<Double> bounds, List<Double> rates) implements ScenarioDraftAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScenarioDraft item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
