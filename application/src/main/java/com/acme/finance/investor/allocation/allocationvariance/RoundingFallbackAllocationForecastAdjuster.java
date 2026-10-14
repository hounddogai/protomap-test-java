package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackAllocationForecastAdjuster(double step) implements FallbackAllocationForecastFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackAllocationForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
