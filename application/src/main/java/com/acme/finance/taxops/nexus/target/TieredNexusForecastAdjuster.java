package com.acme.finance.taxops.nexus.target;

import java.util.List;

public record TieredNexusForecastAdjuster(List<Double> bounds, List<Double> rates) implements NexusForecastFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(NexusForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
