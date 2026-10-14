package com.acme.finance.cashmgmt.forecast.plan;

public final class ForecastAllocations {
    private ForecastAllocations() {}

    /** Starts a forecast allocation in status created. */
    public static ForecastAllocation newForecastAllocation(String code, String title) {
        return new ForecastAllocation(code, title, "", 0.0, "", "", 0, "", ForecastAllocationStatus.CREATED);
    }
}
