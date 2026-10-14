package com.acme.finance.investor.allocation.allocationvariance;

/** One step of the fallback allocation forecast calculation. */
public interface FallbackAllocationForecastFactor {
    String describe();

    double adjust(FallbackAllocationForecast item, double value);
}
