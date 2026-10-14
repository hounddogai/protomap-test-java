package com.acme.finance.investor.allocation.allocationvariance;

public record PercentFallbackAllocationForecastAdjuster(double percent) implements FallbackAllocationForecastFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackAllocationForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
