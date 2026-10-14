package com.acme.finance.investor.allocation.allocationvariance;

public final class FallbackAllocationForecasts {
    private FallbackAllocationForecasts() {}

    /** Starts a fallback allocation forecast in status requested. */
    public static FallbackAllocationForecast newFallbackAllocationForecast(String code, String title) {
        return new FallbackAllocationForecast(code, title, 0.0, 0, "", "", FallbackAllocationForecastStatus.REQUESTED);
    }
}
