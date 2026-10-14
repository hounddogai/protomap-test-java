package com.acme.finance.credit.covenant.cycle;

public record CapLegacyCovenantForecastAdjuster(double cap) implements LegacyCovenantForecastFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyCovenantForecast item, double value) {
        return Math.min(value, cap);
    }
}
