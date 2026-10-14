package com.acme.finance.investor.allocation.estimate;

public final class AllocationForecasts {
    private AllocationForecasts() {}

    /** Starts a allocation forecast in status created. */
    public static AllocationForecast newAllocationForecast(String code, String name) {
        return new AllocationForecast(code, name, 0, "", 0.0, 0.0, 0, 0.0, AllocationForecastStatus.CREATED);
    }
}
