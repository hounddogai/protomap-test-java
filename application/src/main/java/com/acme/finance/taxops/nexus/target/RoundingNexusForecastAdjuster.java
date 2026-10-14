package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNexusForecastAdjuster(double step) implements NexusForecastFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NexusForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
