package com.acme.finance.investor.allocation.allocationvariance;

public record MinimumFallbackAllocationForecastAdjuster(double minimum) implements FallbackAllocationForecastFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackAllocationForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
