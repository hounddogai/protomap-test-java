package com.acme.finance.investor.allocation.allocationvariance;

public record CapFallbackAllocationForecastAdjuster(double cap) implements FallbackAllocationForecastFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackAllocationForecast item, double value) {
        return Math.min(value, cap);
    }
}
