package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackAllocationForecastAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackAllocationForecastFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackAllocationForecast item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
