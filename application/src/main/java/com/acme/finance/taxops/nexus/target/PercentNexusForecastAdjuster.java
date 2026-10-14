package com.acme.finance.taxops.nexus.target;

public record PercentNexusForecastAdjuster(double percent) implements NexusForecastFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NexusForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
